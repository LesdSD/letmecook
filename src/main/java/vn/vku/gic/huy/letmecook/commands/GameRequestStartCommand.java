package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;




public class GameRequestStartCommand extends Command {

	


	public static final String KEYWORD = "START";

	


	public GameRequestStartCommand() {
	}

	




	public static GameRequestStartCommand fromArguments(String arguments)
		throws MalformedException {
		if (arguments != null && !arguments.isEmpty()) {
			throw new MalformedException("expected null or empty arguments");
		}

		return new GameRequestStartCommand();
	}

	



	@Override
	public String toString() {
		return super.toString() + GameRequestStartCommand.KEYWORD;
	}
}
