package vn.vku.gic.huy.letmecook.server;

import vn.vku.gic.huy.letmecook.commands.Command;
import vn.vku.gic.huy.letmecook.commands.GameTimeCommand;
import vn.vku.gic.huy.letmecook.commands.HighscoresCommand;
import vn.vku.gic.huy.letmecook.commands.LobbyOpenCommand;
import vn.vku.gic.huy.letmecook.commands.LobbyReadyCommand;
import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.Messenger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;




public class Lobby {

	


	public final boolean isServerSide;

	


	private final String name;

	



	private final List<Actor> actors = Collections.synchronizedList(new ArrayList<Actor>());

	boolean tutorial;

	


	boolean gameIsRunning;

	


	private Integer clientLatestScore = null;

	


	private Game game;

	




	public Lobby(boolean isServerSide, String name) {
		assert name != null : "name is null";

		this.isServerSide = isServerSide;
		this.name = name;
	}

	



	public boolean isTutorial() {
		return tutorial;
	}

	



	public void setTutorial(boolean tutorial) {
		this.tutorial = tutorial;
	}

	



	public String getName() {
		return this.name;
	}

	



	public Actor[] getActors() {
		return this.actors.toArray(new Actor[0]);
	}

	



	public Optional<Integer> getClientLatestScore() {
		return Optional.ofNullable(this.clientLatestScore);
	}

	



	public boolean isEmpty() {
		return this.actors.isEmpty();
	}

	




	public boolean contains(Actor actor) {
		return this.actors.contains(actor);
	}

	



	public void addMember(Actor actor) {
		assert actor != null : "actor is null";

		synchronized (this.actors) {
			assert !this.actors.contains(actor) : "members already contain this actor";

			this.actors.add(actor);
		}
	}

	



	public void removeMember(Actor actor) {
		assert actor != null : "actor is null";

		synchronized (this.actors) {
			assert this.actors.contains(actor) : "members do not contain this actor";

			this.actors.remove(actor);
		}
	}

	



	void broadcast(Command... commands) {
		synchronized (this.actors) { 		
			for (var member : this.actors) {
				member.sendCommands(commands);
			}
		}
	}

	




	void broadcastToOthers(Command command, Actor exception) {
		synchronized (this.actors) { 		
			for (var actor : this.actors) {
				if (actor != exception) {
					actor.sendCommands(command);
				}
			}
		}
	}

	



	public synchronized boolean gameIsRunning() {
		assert this.game == null || this.gameIsRunning : "game exists but is not marked as running";

		return this.gameIsRunning;
	}

	



	public synchronized boolean isEveryoneReady() {
		synchronized (this.actors) {
			for (Actor actor : this.actors) {
				if (!actor.member().orElseThrow().isReady()) {
					return false;
				}
			}
		}

		return true;
	}

	



	public synchronized void setGameIsRunning(boolean value) {
		this.gameIsRunning = value;
	}

	



	public synchronized void startGame(int ticksUntilFinished) {
		this.setGameIsRunning(true);

		this.game = new Game(this, ticksUntilFinished, null);
	}

	



	public Optional<Game> game() {
		return Optional.ofNullable(this.game);
	}

	



	public synchronized void stopGame(boolean keepGameIsRunningState) {
		if (!this.gameIsRunning()) {
			return;
		}

		this.setGameIsRunning(keepGameIsRunningState);

		if (this.game == null) {
			return;
		}

		this.clientLatestScore = this.game.getScore();
		this.game.stop();

		
		if (this.isServerSide) {
			List<String> names = new ArrayList<>();

			for (var actor : this.getActors()) {
				if (actor.member().orElseThrow().player().isPresent()) {
					names.add(actor.record().orElseThrow().getNickname());
				}
			}

			Server.the().getHighscores()
				.submitScore(new Highscore(names.toArray(new String[0]), this.game.getScore()));

			Messenger.info("Sent highscores.");
			Server.the()
				.broadcastToActorsWithRecord(new HighscoresCommand(Server.the().getHighscores()));
		}

		this.game = null;
		synchronized (this.actors) {
			for (var actor : this.actors) {
				actor.member().orElseThrow().clearPlayer();
			}
		}
	}

	



	public Command[] readyStatesRepresentedAsCommands() {
		var commands = new ArrayList<Command>();

		for (var actor : this.getActors()) {
			commands.add(Command.withSubject(actor.getIdentifier(),
				new LobbyReadyCommand(actor.member().orElseThrow().isReady())));
		}

		return commands.toArray(new Command[0]);
	}

	



	public Command[] representedAsCommands() {
		var commands = new ArrayList<Command>();

		try {
			commands.add(new LobbyOpenCommand(this.getName()));

			if (this.gameIsRunning()) {
				try {
					commands.add(new GameTimeCommand(this.getName(),
						this.game().orElseThrow().ticksUntilGameOver.get()));
				} catch (MalformedException e) {
					assert false : "lobby returned malformed name";
				}
			}
		} catch (MalformedException ignored) {
			assert false : "record returned malformed nickname";
		}

		return commands.toArray(new Command[0]);
	}
}
