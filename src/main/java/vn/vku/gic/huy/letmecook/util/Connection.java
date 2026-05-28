package vn.vku.gic.huy.letmecook.util;

import vn.vku.gic.huy.letmecook.commands.Command;
import vn.vku.gic.huy.letmecook.commands.PingCommand;
import vn.vku.gic.huy.letmecook.commands.PongCommand;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;




public class Connection {

	


	private final Socket socket;

	


	private final BufferedReader in;

	


	private final PrintWriter out;

	


	private final Consumer<Command> commandConsumer;

	


	private final Thread listener;

	



	private final AtomicBoolean listenerAlive = new AtomicBoolean(true);

	


	private final AtomicBoolean awaitingPong = new AtomicBoolean();

	






	public Connection(String name, InetAddress address, int port, Consumer<Command> commandConsumer)
		throws IOException, SecurityException, IllegalArgumentException, NullPointerException {
		this(name, new Socket(address, port), commandConsumer);
	}

	





	public Connection(String name, Socket socket, Consumer<Command> commandConsumer)
		throws IOException {
		assert name != null : "name cannot be null";
		assert socket != null : "socket cannot be null";
		assert commandConsumer != null : "commandConsumer cannot be null";

		this.socket = socket;

		this.in = new BufferedReader(
			new InputStreamReader(this.socket.getInputStream(), StandardCharsets.UTF_8));

		this.out = new PrintWriter(
			new OutputStreamWriter(this.socket.getOutputStream(), StandardCharsets.UTF_8), true);

		this.commandConsumer = commandConsumer;

		this.listener = new Thread(this::listen, name + "-listen");
		this.listener.setDaemon(true);
		this.listener.start();
	}

	




	public static String addressForSocket(Socket socket) {
		return (((InetSocketAddress) socket.getRemoteSocketAddress()).getAddress()).toString()
			.replace("/", "");
	}

	


	private void listen() {
		String commandString;

		while (!Thread.currentThread().isInterrupted()) {
				try {
					commandString = this.in.readLine();
				} catch (SocketException e) {
					if (!Thread.currentThread().isInterrupted()) {
						Messenger.error(e, "Cannot access socket - stopping listener");
					}
					break;
			} catch (IOException e) {
				Messenger.error(e, "An IO error occurred while listening - stopping listener");
				break;
			}
			if (commandString == null) {
				Messenger.warn("Cannot read from in stream - stopping listener");
				break;
			}

			this.consumeString(commandString);
		}

		this.listenerAlive.set(false);

		Messenger.info("Listener died");
	}

	



	private void consumeString(String string) {
		Command command;
		try {
			command = Command.fromString(string);
		} catch (MalformedException e) {
			Messenger.warn("Ignoring malformed command: " + string);
			return;
		}

		if (command instanceof PingCommand) {
			this.sendCommandIfAlive(new PongCommand());
			} else if (command instanceof PongCommand) {
				this.awaitingPong.set(false);
			} else {
				this.commandConsumer.accept(command);
			}
	}

	



	public boolean isDead() {
		return !this.listenerAlive.get();
	}

		



		public void sendCommandIfAlive(Command command) {
			if (this.isDead()) {
				return;
			}

			this.out.println(command);
		}

	



	public boolean isAwaitingPong() {
		return this.awaitingPong.get();
	}

	


	public void ping() {
		
		this.awaitingPong.set(true);
		this.sendCommandIfAlive(new PingCommand());
	}

	



	public String getAddress() {
		return Connection.addressForSocket(this.socket);
	}

	


	public void destroy() {
		assert this.socket != null : "socket is null";
		assert this.in != null : "in is null";
		assert this.out != null : "out is null";

		
		if (!this.isDead()) {
			this.listener.interrupt();
		}
		
		try {
			this.socket.close();
		} catch (IOException e) {
			Messenger.warn(e,
				"An IO error occurred while closing a connection's socket - ignoring");
		}

		

		try {
			this.in.close();
		} catch (IOException e) {
			Messenger.warn(e,
				"An IO error occurred while closing a connection's 'in' - ignoring");
		}

		this.out.close();
		}
	}
