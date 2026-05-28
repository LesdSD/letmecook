package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;




public class PingCommand extends Command {

	


	public static final String KEYWORD = "PING";

	


	public PingCommand() {
	}

	





	public static PingCommand fromArguments(String arguments) throws MalformedException {
		if (arguments != null && !arguments.isEmpty()) {
			throw new MalformedException("expected null or empty arguments");
		}

		return new PingCommand();
	}

	



	@Override
	public String toString() {
		return super.toString() + PingCommand.KEYWORD;
	}

}
