package vn.vku.gic.huy.letmecook.util;

import vn.vku.gic.huy.letmecook.gui.Units;




public class Vector {

	


	private Units x;

	


	private Units y;

	




	public Vector(final Units x, final Units y) {
		assert x != null && y != null;

		this.x = x;
		this.y = y;
	}

	




	public Vector(final String string) throws MalformedException {
		try {
			String[] xy = string.split(",", 2);

			this.x = new Units(Double.parseDouble(xy[0]));
			this.y = new Units(Double.parseDouble(xy[1]));
		} catch (NullPointerException | IndexOutOfBoundsException | NumberFormatException e) {
			throw new MalformedException("malformed component(s)");
		}
	}

	





	public static Vector between(final Coords a, final Coords b) {
		return new Vector(new Units(b.getX().u() - a.getX().u()),
			new Units(b.getY().u() - a.getY().u()));
	}

	



	public final Units getX() {
		return this.x;
	}

	



	public void setX(final Units x) {
		this.x = x;
	}

	



	public final Units getY() {
		return this.y;
	}

	



	public void setY(final Units y) {
		this.y = y;
	}

	



	public final Units magnitude() {
		return new Units(Math.sqrt(Math.pow(this.getX().u(), 2) + Math.pow(this.getY().u(), 2)));
	}

	




	public final Vector withMagnitude(final Units magnitude) {
		if (this.magnitude().u() == 0) {
			return new Vector(new Units(0), new Units(0));
		}

		double factor = magnitude.u() / this.magnitude().u();

		return new Vector(new Units(this.getX().u() * factor), new Units(this.getY().u() * factor));
	}

	



	@Override
	public String toString() {
		return this.x + "," + this.y;
	}

	




	@Override
	public boolean equals(final Object object) {
		if (!(object instanceof final Vector that)) {
			return false;
		}

		return this.getX().u() == that.getX().u() && this.getY().u() == that.getY().u();
	}
}
