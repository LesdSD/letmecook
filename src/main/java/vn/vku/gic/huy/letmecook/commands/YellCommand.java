package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.SanitizedLine;




public class YellCommand extends Command {

	


	public static final String KEYWORD = "YELL";

	


	private final SanitizedLine message;

	




	public YellCommand(String message) throws MalformedException {
		this.message = SanitizedLine.createOrThrow(message);
	}

	





	public static YellCommand fromArguments(String arguments) throws MalformedException {
		return new YellCommand(arguments);
	}

	



	public String getMessage() {
		return this.message.toString();
	}

	



	@Override
	public String toString() {
		return super.toString() + YellCommand.KEYWORD + " " + this.getMessage();
	}
}
