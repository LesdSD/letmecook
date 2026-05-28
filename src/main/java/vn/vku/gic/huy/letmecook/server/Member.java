package vn.vku.gic.huy.letmecook.server;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;




public class Member {

	


	private final Lobby lobby;

	


	private final AtomicBoolean ready = new AtomicBoolean();

	


	private Player player;

	



	public Member(Lobby lobby) {
		assert lobby != null : "lobby is null";

		this.lobby = lobby;
	}

	



	public boolean isReady() {
		return this.ready.get();
	}

	



	public void setReady(boolean ready) {
		this.ready.set(ready);
	}

	



	public synchronized Optional<Player> player() {
		if (this.player == null) {
			return Optional.empty();
		}

		return Optional.of(this.player);
	}

	



	public synchronized void setPlayer(Player player) {
		assert this.player().isEmpty();

		this.player = player;
	}

	


	public synchronized void clearPlayer() {
		this.player = null;
	}

	



	public Lobby getLobby() {
		return this.lobby;
	}
}
