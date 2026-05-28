package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.orders.Stack;
import vn.vku.gic.huy.letmecook.orders.State;
import vn.vku.gic.huy.letmecook.util.Identifier;
import vn.vku.gic.huy.letmecook.util.MalformedException;





public class GameUpdateWorkbenchCommand extends Command {

	


	public static final String KEYWORD = "WORKBENCH";

	


	private final Identifier identifier;

	


	private final State state;

	


	private final Stack contents;

	


	private final int ticksUntilStateChange;

	private final int customerAppearance;

	





	public GameUpdateWorkbenchCommand(Identifier identifier, State state, Stack contents,
		int ticksUntilStateChange) {
		this(identifier, state, contents, ticksUntilStateChange, 0);
	}

	public GameUpdateWorkbenchCommand(Identifier identifier, State state, Stack contents,
		int ticksUntilStateChange, int customerAppearance) {
		this.identifier = identifier;
		this.state = state;
		this.contents = contents;
		this.ticksUntilStateChange = ticksUntilStateChange;
		this.customerAppearance = customerAppearance;
	}

	




	public static GameUpdateWorkbenchCommand fromArguments(String arguments)
		throws MalformedException {
		if (arguments == null) {
			throw new MalformedException("arguments is null");
		}

		var isct 		 = arguments.split(" ", 5);
		if (isct.length != 4 && isct.length != 5) {
			throw new MalformedException("malformed arguments");
		}

		return new GameUpdateWorkbenchCommand(Identifier.fromString(isct[0]),
			State.fromString(isct[1]), Stack.fromString(isct[2]), Integer.parseInt(isct[3]),
			isct.length == 5 ? Integer.parseInt(isct[4]) : 0);
	}

	



	public Identifier getWorkbenchIdentifier() {
		return this.identifier;
	}

	



	public State getState() {
		return this.state;
	}

	



	public Stack getContents() {
		return this.contents;
	}

	



	public int getTicksUntilStateChange() {
		return this.ticksUntilStateChange;
	}

	public int getCustomerAppearance() {
		return this.customerAppearance;
	}

	



	@Override
	public String toString() {
		return super.toString() + GameUpdateWorkbenchCommand.KEYWORD + " "
			+ this.getWorkbenchIdentifier()
			+ " "
			+ this.getState() + " " + this.getContents() + " " + this.getTicksUntilStateChange()
			+ " " + this.getCustomerAppearance();
	}
}
