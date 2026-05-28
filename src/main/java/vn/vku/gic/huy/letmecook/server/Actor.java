package vn.vku.gic.huy.letmecook.server;

import vn.vku.gic.huy.letmecook.commands.Command;
import vn.vku.gic.huy.letmecook.commands.IntroduceCommand;
import vn.vku.gic.huy.letmecook.commands.LobbyJoinCommand;
import vn.vku.gic.huy.letmecook.util.Connection;
import vn.vku.gic.huy.letmecook.util.Identifier;
import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.Messenger;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Consumer;




public final class Actor {

	


	private final Identifier identifier;

	


	private Connection connection;

	


	private Record record;

	


	private Member member;

	


	Actor() {
		this.identifier = Server.the().nextIdentifier();
	}

	



	public Actor(Identifier identifier) {
		this.identifier = identifier;
	}

	



	public Identifier getIdentifier() {
		return this.identifier;
	}

	



	private void consumeCommand(Command command) {
		
		if (!command.getSubject().isNone()) {
			Messenger.warn("Receiving non-anonymous command \"" + command + "\" from client");
		}
		command.setSubject(this.identifier);

		
		Server.the().queueCommand(new Request(this, command));
	}

	




	void createConnection(Socket socket) throws IOException {
		assert this.connection().isEmpty();
		assert socket != null : "socket is null";

		this.connection = new Connection("conn-" + this.getIdentifier(), socket,
			this::consumeCommand);
	}

	



	Optional<Connection> connection() {
		return this.connection == null ? Optional.empty() : Optional.of(this.connection);
	}

	



	String getAddress() {
		assert this.connection().isPresent() : "no connection";

		return this.connection.getAddress();
	}

	



	void sendCommands(Command... commands) {
		assert this.connection().isPresent() : "no connection";

		for (var command : commands) {
			assert command != null : "command is null";

			this.connection.sendCommandIfAlive(command);
		}
	}

	


	void destroyAndRemoveConnection() {
		assert this.connection().isPresent() : "cannot destroy non-existent connection";

		this.connection.destroy();
		this.connection = null;
	}

	




	void replaceConnection(Socket newSocket) throws IOException {
		this.destroyAndRemoveConnection();
		this.createConnection(newSocket);
	}

	



	public synchronized Optional<Record> record() {
		return this.record == null ? Optional.empty() : Optional.of(this.record);
	}

	



	public synchronized void setRecord(Record record) {
		assert this.record().isEmpty() : "actor already attached to record";
		assert record != null : "record is null";

		this.record = record;
	}

	



	public synchronized Optional<Member> member() {
		return this.member == null ? Optional.empty() : Optional.of(this.member);
	}

	



	public synchronized void setLobby(Lobby lobby) {
		assert this.member().isEmpty() : "already member of a lobby";
		assert lobby != null : "lobby is null";
		assert !lobby.contains(this) : "lobby already contains this actor";

		this.member = new Member(lobby);
	}

	


	public synchronized void clearLobby() {
		assert this.member().isPresent();

		this.member = null;
	}

	


	public void destroy() {
		if (this.connection().isPresent()) {
			this.destroyAndRemoveConnection();
		}
	}

	



	public Command[] representedAsCommands() {
		var commands = new ArrayList<Command>();

		if (this.record().isPresent()) {
			try {
				commands.add(Command.withSubject(this.getIdentifier(),
					new IntroduceCommand(this.record().orElseThrow().getNickname())));

				if (this.member().isPresent()) {
					commands.add(Command.withSubject(this.getIdentifier(), new LobbyJoinCommand(
						this.member().orElseThrow().getLobby().getName())));
				}
			} catch (MalformedException e) {
				assert false : "actor or lobby returned malformed nickname or lobby name";
			}
		}

		return commands.toArray(new Command[0]);
	}
}
