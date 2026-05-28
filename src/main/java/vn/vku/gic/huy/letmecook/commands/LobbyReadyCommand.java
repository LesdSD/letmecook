package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;




public class LobbyReadyCommand extends Command {

	


	public static final String KEYWORD = "READY";

	


	private final boolean ready;

	



	public LobbyReadyCommand(boolean ready) {
		this.ready = ready;
	}

	




	public static LobbyReadyCommand fromArguments(String arguments)
		throws MalformedException {
		return new LobbyReadyCommand(Boolean.parseBoolean(arguments));
	}

	



	public boolean getReady() {
		return this.ready;
	}

	



	@Override
	public String toString() {
		return super.toString() + LobbyReadyCommand.KEYWORD + " " + this.getReady();
	}
}
