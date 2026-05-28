package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.SanitizedName;




public class LobbyJoinCommand extends Command {

	


	public static final String KEYWORD = "JOIN";
	


	private final SanitizedName lobbyName;

	




	public LobbyJoinCommand(String lobbyName) throws MalformedException {
		this.lobbyName = SanitizedName.createOrThrow(lobbyName);
	}

	




	public static LobbyJoinCommand fromArguments(String arguments)
		throws MalformedException {
		return new LobbyJoinCommand(arguments);
	}

	



	public String getLobbyName() {
		return this.lobbyName.toString();
	}

	



	@Override
	public String toString() {
		return super.toString() + LobbyJoinCommand.KEYWORD + " " + this.lobbyName;
	}
}
