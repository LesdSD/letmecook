package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.SanitizedName;




public class LobbyOpenCommand extends Command {

	


	public static final String KEYWORD = "OPEN";

	


	private final SanitizedName lobbyName;

	




	public LobbyOpenCommand(String lobbyName) throws MalformedException {
		this.lobbyName = SanitizedName.createOrThrow(lobbyName);
	}

	





	public static LobbyOpenCommand fromArguments(String arguments) throws MalformedException {
		return new LobbyOpenCommand(arguments);
	}

	



	public String getLobbyName() {
		return this.lobbyName.toString();
	}

	@Override
	



	public String toString() {
		return super.toString() + LobbyOpenCommand.KEYWORD + " " + this.lobbyName;
	}
}
