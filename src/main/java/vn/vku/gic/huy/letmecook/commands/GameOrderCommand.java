package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.orders.Order;
import vn.vku.gic.huy.letmecook.util.Identifier;
import vn.vku.gic.huy.letmecook.util.MalformedException;

public class GameOrderCommand extends Command {

	


	public static final String KEYWORD = "ORDER";

	


	private final Identifier identifier;

	


	private final Order order;

	




	public GameOrderCommand(Identifier identifier, Order order) {
		this.identifier = identifier;
		this.order = order;
	}

	





	public static GameOrderCommand fromArguments(String arguments) throws MalformedException {
		if (arguments == null) {
			throw new MalformedException("arguments is null");
		}

		var io 		 = arguments.split(" ", 2);
		if (io.length != 2) {
			throw new MalformedException("malformed arguments");
		}

		return new GameOrderCommand(Identifier.fromString(io[0]), Order.fromString(io[1]));
	}

	



	public Identifier getWorkbenchIdentifier() {
		return this.identifier;
	}

	



	public Order getOrder() {
		return this.order;
	}

	



	@Override
	public String toString() {
		return super.toString() + GameOrderCommand.KEYWORD + " " + this.getWorkbenchIdentifier()
			+ " " + this.getOrder();
	}
}
