package vn.vku.gic.huy.letmecook.server;

import vn.vku.gic.huy.letmecook.commands.Command;




public class Request {

	


	private final Actor actor;

	


	private final Command command;

	


	private final Lobby lobby;

	




	public Request(Actor actor, Command command) {
		assert actor != null : "actor is null";
		assert command != null : "command is null";

		this.actor = actor;
		this.command = command;
		this.lobby = null;
	}

	




	public Request(Lobby lobby, Command command) {
		assert lobby != null : "lobby is null";
		assert command != null : "command is null";

		this.actor = null;
		this.command = command;
		this.lobby = lobby;
	}

	



	public Actor getActor() {
		return this.actor;
	}

	



	public Command getCommand() {
		return this.command;
	}

	



	public Lobby getLobby() {
		return this.lobby;
	}
}
