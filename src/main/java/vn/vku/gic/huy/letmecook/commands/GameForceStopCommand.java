package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;




public class GameForceStopCommand extends Command {

	


	public static final String KEYWORD = "STOP";

	


	public GameForceStopCommand() {
	}

	





	public static GameForceStopCommand fromArguments(String arguments) throws MalformedException {
		if (arguments != null && !arguments.isEmpty()) {
			throw new MalformedException("expected null or empty arguments");
		}

		return new GameForceStopCommand();
	}

	



	@Override
	public String toString() {
		return super.toString() + GameForceStopCommand.KEYWORD;
	}
}
