package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.server.Highscores;
import vn.vku.gic.huy.letmecook.util.MalformedException;

public class HighscoresCommand extends Command {

	


	public static final String KEYWORD = "SCORES";

	


	private final Highscores highscores;

	



	public HighscoresCommand(Highscores highscores) {
		this.highscores = highscores;
	}

	





	public static HighscoresCommand fromArguments(String arguments) throws MalformedException {
		return new HighscoresCommand(Highscores.fromString(arguments));
	}

	



	public Highscores getHighscores() {
		return this.highscores;
	}

	@Override
	



	public String toString() {
		return super.toString() + HighscoresCommand.KEYWORD + " " + this.getHighscores().toString();
	}
}
