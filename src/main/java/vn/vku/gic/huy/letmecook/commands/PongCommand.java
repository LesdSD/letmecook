package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;




public class PongCommand extends Command {

	


	public static final String KEYWORD = "PONG";

	


	public PongCommand() {
	}

	





	public static PongCommand fromArguments(String arguments) throws MalformedException {
		if (arguments != null && !arguments.isEmpty()) {
			throw new MalformedException("expected null or empty arguments");
		}

		return new PongCommand();
	}

	



	@Override
	public String toString() {
		return super.toString() + PongCommand.KEYWORD;
	}
}
