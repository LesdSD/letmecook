package vn.vku.gic.huy.letmecook.util;

import java.util.Objects;




public class Identifier {

	


	public static final Identifier NONE = new Identifier(0);

	


	final int identifier;

	



	Identifier(int identifier) {
		assert identifier >= 0;

		this.identifier = identifier;
	}

	





	public static Identifier fromString(String string) throws MalformedException {
		int identifier;

		try {
			identifier = Integer.parseInt(string);
		} catch (NumberFormatException e) {
			identifier = -1;
		}

		if (identifier < 0) {
			throw new MalformedException("malformed identifier");
		}

		return new Identifier(identifier);
	}

	



	public boolean isNone() {
		return this.equals(Identifier.NONE);
	}

	



	public boolean isSome() {
		return !this.isNone();
	}

	




	@Override
	public boolean equals(Object that) {
		if (!(that instanceof Identifier)) {
			return false;
		}

		return this.identifier == ((Identifier) that).identifier;
	}

	



	@Override
	public int hashCode() {
		return Objects.hash(this.identifier);
	}

	



	@Override
	public String toString() {
		return String.valueOf(this.identifier);
	}
}
