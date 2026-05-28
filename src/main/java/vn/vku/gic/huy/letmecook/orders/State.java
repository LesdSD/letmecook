package vn.vku.gic.huy.letmecook.orders;

import vn.vku.gic.huy.letmecook.util.MalformedException;
import java.util.Optional;




public enum State {

	IDLE, ACTIVE, FINISHED, EXPIRED;

	





	public static State fromString(String string) throws MalformedException {
		try {
			return State.valueOf(string);
		} catch (IllegalArgumentException e) {
			throw new MalformedException("bad state");
		}
	}

	




	public static Optional<State> optionalFromString(String string) {
		try {
			return Optional.of(State.fromString(string));
		} catch (MalformedException e) {
			return Optional.empty();
		}
	}

	



	@Override
	public final String toString() {
		return this.name();
	}
}
