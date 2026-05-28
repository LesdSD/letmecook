package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.orders.Stack;
import vn.vku.gic.huy.letmecook.util.MalformedException;




public class PlayerHoldingCommand extends Command {

	


	public static final String KEYWORD = "HAND";

	


	private final Stack stack;

	



	public PlayerHoldingCommand(Stack stack) {
		assert stack != null;

		this.stack = stack;
	}

	





	public static PlayerHoldingCommand fromArguments(String arguments) throws MalformedException {
		return new PlayerHoldingCommand(Stack.fromString(arguments));
	}

	



	public Stack getStack() {
		return this.stack;
	}

	



	@Override
	public String toString() {
		return super.toString() + PlayerHoldingCommand.KEYWORD + " " + this.stack;
	}
}
