package vn.vku.gic.huy.letmecook.commands;

import vn.vku.gic.huy.letmecook.util.MalformedException;




public class GameScoreCommand extends Command {

	


	public static final String KEYWORD = "SCORE";

	


	private final int score;

	



	public GameScoreCommand(final int score) {
		this.score = score;
	}

	





	public static GameScoreCommand fromArguments(String arguments) throws MalformedException {
		if (arguments == null) {
			throw new MalformedException("null arguments");
		}

		return new GameScoreCommand(Integer.parseInt(arguments));
	}

	



	public int getScore() {
		return this.score;
	}

	



	@Override
	public String toString() {
		return super.toString() + GameScoreCommand.KEYWORD + " " + this.getScore();
	}
}
