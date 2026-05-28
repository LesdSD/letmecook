package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.Identifier;
import vn.vku.gic.huy.letmecook.util.MalformedException;




public class DisappearCommand extends Command {

	


	public static final String KEYWORD = "BYE";

	


	public DisappearCommand() {
	}

	





	public static DisappearCommand fromArguments(String arguments) throws MalformedException {
		if (arguments != null && !arguments.isEmpty()) {
			throw new MalformedException("expected null or empty arguments");
		}

		return new DisappearCommand();
	}

	



	@Override
	public String toString() {
		return super.toString() + DisappearCommand.KEYWORD;
	}
}
