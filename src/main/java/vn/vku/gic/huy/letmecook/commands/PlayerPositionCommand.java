package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.MalformedException;




public class PlayerPositionCommand extends Command {

	


	public static final String KEYWORD = "POSITION";

	


	private final Coords coords;

	



	public PlayerPositionCommand(Coords coordsOrRect) {
		this.coords = new Coords(coordsOrRect.getX(), coordsOrRect.getY());
	}

	





	public static PlayerPositionCommand fromArguments(String arguments) throws MalformedException {
		if (arguments == null) {
			throw new MalformedException("null arguments");
		}

		return new PlayerPositionCommand(new Coords(arguments));
	}

	



	public Coords getCoords() {
		return this.coords;
	}

	



	@Override
	public String toString() {
		return super.toString() + PlayerPositionCommand.KEYWORD + " " + this.getCoords();
	}
}
