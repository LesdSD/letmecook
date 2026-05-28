package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.SanitizedName;




public class LobbyCloseCommand extends Command {

	


	public static final String KEYWORD = "CLOSE";

	


	private final SanitizedName lobbyName;

	




	public LobbyCloseCommand(String lobbyName) throws MalformedException {
		this.lobbyName = SanitizedName.createOrThrow(lobbyName);
	}

	





	public static LobbyCloseCommand fromArguments(String arguments) throws MalformedException {
		return new LobbyCloseCommand(arguments);
	}

	



	public String getLobbyName() {
		return this.lobbyName.toString();
	}

	@Override
	



	public String toString() {
		return super.toString() + LobbyCloseCommand.KEYWORD + " " + this.lobbyName;
	}
}
