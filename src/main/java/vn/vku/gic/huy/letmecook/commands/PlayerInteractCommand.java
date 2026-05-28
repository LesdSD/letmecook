package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;




public class PlayerInteractCommand extends Command {

	


	public static final String KEYWORD = "INTERACT";

	


	public PlayerInteractCommand() {
	}

	





	public static PlayerInteractCommand fromArguments(String arguments) throws MalformedException {
		if (arguments != null && !arguments.isEmpty()) {
			throw new MalformedException("expected null or empty arguments");
		}

		return new PlayerInteractCommand();
	}

	



	@Override
	public String toString() {
		return super.toString() + PlayerInteractCommand.KEYWORD;
	}
}
