package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.Identifier;
import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.SanitizedLine;




public abstract class Command {

	


	private Identifier subject = Identifier.NONE;

	





	public static Command fromString(String string) throws MalformedException {
		if (!SanitizedLine.qualifies(string)) {
			throw new MalformedException("not a safe string");
		}

		String[] ika = string.split(" ", 3); 		
		if (ika.length < 2) {
			throw new MalformedException("missing keyword");
		}
		String arguments = ika.length == 3 ? ika[2] : null;

		Command command = switch (ika[1]) {
			case PingCommand.KEYWORD -> PingCommand.fromArguments(arguments);
			case PongCommand.KEYWORD -> PongCommand.fromArguments(arguments);
			case DisappearCommand.KEYWORD -> DisappearCommand.fromArguments(arguments);
			case RefreshCommand.KEYWORD -> RefreshCommand.fromArguments(arguments);
			case IntroduceCommand.KEYWORD -> IntroduceCommand.fromArguments(arguments);
			case LobbyOpenCommand.KEYWORD -> LobbyOpenCommand.fromArguments(arguments);
			case LobbyCloseCommand.KEYWORD -> LobbyCloseCommand.fromArguments(arguments);
			case LobbyJoinCommand.KEYWORD -> LobbyJoinCommand.fromArguments(arguments);
			case LobbyLeaveCommand.KEYWORD -> LobbyLeaveCommand.fromArguments(arguments);
			case LobbyReadyCommand.KEYWORD -> LobbyReadyCommand.fromArguments(arguments);
			case GameRequestStartCommand.KEYWORD ->
				GameRequestStartCommand.fromArguments(arguments);
			case GameForceStopCommand.KEYWORD -> GameForceStopCommand.fromArguments(arguments);
			case GameTimeCommand.KEYWORD -> GameTimeCommand.fromArguments(arguments);
			case PlayerPositionCommand.KEYWORD -> PlayerPositionCommand.fromArguments(arguments);
			case ChatCommand.KEYWORD -> ChatCommand.fromArguments(arguments);
			case YellCommand.KEYWORD -> YellCommand.fromArguments(arguments);
			case GameUpdateWorkbenchCommand.KEYWORD ->
				GameUpdateWorkbenchCommand.fromArguments(arguments);
			case GameOrderCommand.KEYWORD -> GameOrderCommand.fromArguments(arguments);
			case PlayerInteractCommand.KEYWORD -> PlayerInteractCommand.fromArguments(arguments);
			case PlayerHoldingCommand.KEYWORD -> PlayerHoldingCommand.fromArguments(arguments);
			case GameScoreCommand.KEYWORD -> GameScoreCommand.fromArguments(arguments);
			case HighscoresCommand.KEYWORD -> HighscoresCommand.fromArguments(arguments);
			case GameParticipateCommand.KEYWORD -> GameParticipateCommand.fromArguments(arguments);
			default -> throw new MalformedException("unknown keyword");
		};

		command.setSubject(Identifier.fromString(ika[0]));

		return command;
	}

	





	public static Command withSubject(Identifier subject, Command command) {
		assert subject.isSome();

		command.setSubject(subject);

		return command;
	}

	



	public Identifier getSubject() {
		return this.subject;
	}

	



	public void setSubject(Identifier subject) {
		this.subject = subject;
	}

	



	@Override
	public String toString() {
		return this.subject + " ";
	}
}
