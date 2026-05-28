package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;




public class LobbyLeaveCommand extends Command {

	


	public static final String KEYWORD = "LEAVE";

	


	public LobbyLeaveCommand() {
	}

	




	public static LobbyLeaveCommand fromArguments(String arguments)
		throws MalformedException {
		if (arguments != null && !arguments.isEmpty()) {
			throw new MalformedException("expected null or empty arguments");
		}

		return new LobbyLeaveCommand();
	}

	



	@Override
	public String toString() {
		return super.toString() + LobbyLeaveCommand.KEYWORD;
	}
}
