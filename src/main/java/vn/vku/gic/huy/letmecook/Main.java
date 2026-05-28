package vn.vku.gic.huy.letmecook;

import vn.vku.gic.huy.letmecook.cli.ClientCLI;
import vn.vku.gic.huy.letmecook.cli.ServerCLI;
import vn.vku.gic.huy.letmecook.client.Client;
import vn.vku.gic.huy.letmecook.gui.ClientGUI;
import vn.vku.gic.huy.letmecook.server.Server;
import vn.vku.gic.huy.letmecook.util.FatalExceptionHandler;
import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.Messenger;
import vn.vku.gic.huy.letmecook.util.SanitizedName;
import java.net.InetAddress;
import java.net.UnknownHostException;
import javafx.application.Application;




public class Main {

	


	public static final long PONG_WAIT_MS = 15_000;

	


	private static final String USAGE =
		"""
			Usage:
			- server <port>
			- client <address>:<port> [<nickname>|$]
			  If "$" is supplied as the nickname, the system name is used.""";

	



	public static void main(String[] args) {
		Thread.setDefaultUncaughtExceptionHandler(new FatalExceptionHandler());

		if (args.length < 1) {
			Main.printUsageAndDie();
		}

		
		if (args[0].equalsIgnoreCase("server")) {
			if (args.length < 2) {
				Main.printUsageAndDie("Missing server port");
			}
			int port = 0;
			try {
				port = Main.parsePort(args[1]);
			} catch (NumberFormatException e) {
				Main.printUsageAndDie("Invalid port");
			}

			Messenger.selectLogger("server");
			new Server(port);
			ServerCLI.awaitAndConsumeActions();
			return;
		}

		
		if (args[0].equalsIgnoreCase("client")) {
			if (args.length < 2) {
				Main.printUsageAndDie("Missing server address");
			}
			String[] addressPortTokens = args[1].split(":");
			if (addressPortTokens.length != 2) {
				Main.printUsageAndDie("Invalid format of address");
			}

			InetAddress address = null;
			int port = 0;
			try {
				address = InetAddress.getByName(addressPortTokens[0]);
				port = Main.parsePort(addressPortTokens[1]);
			} catch (UnknownHostException | SecurityException | NumberFormatException e) {
				Main.printUsageAndDie("Unknown or disallowed server address and port");
			}

			Messenger.selectLogger("client");

			new Client(address, port);

			if (args.length >= 3) {
				try {
					Client.the().setLoginNickname(SanitizedName.createOrThrow(
						args[2].equals("$") ? System.getProperty("user.name") : args[2]));
				} catch (MalformedException e) {
					Messenger.warn("Ignoring malformed login nickname.");
				}
			}

			new Thread(() -> Application.launch(ClientGUI.class, args),
				"luc-jfx-launcher").start();

			ClientCLI.awaitAndConsumeActions();

			return;
		}

		Main.printUsageAndDie();
	}

	





	private static int parsePort(String port) throws NumberFormatException {
		return Integer.parseInt(port);
	}

	



	public static void printUsageAndDie(String message) {
		System.err.println("Error: " + message + "\n");

		Main.printUsageAndDie();
	}

	


	public static void printUsageAndDie() {
		System.err.println(Main.USAGE);

		System.exit(1);
	}

}
