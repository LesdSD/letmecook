package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.SanitizedName;




public class GameTimeCommand extends Command {

	


	public static final String KEYWORD = "TIME";

	


	private final SanitizedName lobbyName;

	


	private final int ticksUntilFinished;

	





	public GameTimeCommand(String lobbyName, int ticksUntilFinished) throws MalformedException {
		this.lobbyName = SanitizedName.createOrThrow(lobbyName);
		this.ticksUntilFinished = ticksUntilFinished;
	}

	





	public static GameTimeCommand fromArguments(String arguments) throws MalformedException {
		if (arguments == null) {
			throw new MalformedException("arguments is null");
		}

		var lobbyAndTicks = arguments.split(" ", 2);

		if (lobbyAndTicks.length != 2) {
			throw new MalformedException("malformed arguments");
		}

		return new GameTimeCommand(lobbyAndTicks[0], Integer.parseUnsignedInt(lobbyAndTicks[1]));
	}

	



	public String getLobbyName() {
		return this.lobbyName.toString();
	}

	



	public int getTicksUntilFinished() {
		return this.ticksUntilFinished;
	}

	



	@Override
	public String toString() {
		return super.toString() + GameTimeCommand.KEYWORD + " " + this.lobbyName + " "
			+ this.ticksUntilFinished;
	}
}
