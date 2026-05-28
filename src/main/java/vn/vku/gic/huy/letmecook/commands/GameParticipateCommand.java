package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;




public class GameParticipateCommand extends Command {

	


	public static final String KEYWORD = "PARTICIPATE";

	


	public GameParticipateCommand() {
	}

	





	public static GameParticipateCommand fromArguments(String arguments) throws MalformedException {
		if (arguments != null && !arguments.isEmpty()) {
			throw new MalformedException("expected null or empty arguments");
		}

		return new GameParticipateCommand();
	}

	



	@Override
	public String toString() {
		return super.toString() + GameParticipateCommand.KEYWORD;
	}

}
