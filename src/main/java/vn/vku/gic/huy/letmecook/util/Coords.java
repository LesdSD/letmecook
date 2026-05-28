package vn.vku.gic.huy.letmecook.util;

import vn.vku.gic.huy.letmecook.gui.Units;




public class Coords extends Vector {

	




	public Coords(final Units x, final Units y) {
		super(x, y);

		assert x.u() >= 0 && y.u() >= 0 : "negative component(s)";
	}

	




	public Coords(final String string) throws MalformedException {
		super(string);
	}

	





	public static Units distance(Coords a, Coords b) {
		return Vector.between(a, b).magnitude();
	}

	



	@Override
	public void setX(final Units x) {
		assert x.u() >= 0;

		super.setX(x);
	}

	



	@Override
	public void setY(final Units y) {
		assert y.u() >= 0;

		super.setY(y);
	}

	



	public void displace(final Vector vector) {
		this.setX(new Units(Math.max(0, this.getX().u() + vector.getX().u())));
		this.setY(new Units(Math.max(0, this.getY().u() + vector.getY().u())));
	}

	




	public Coords displaced(final Vector vector) {
		Coords coords = new Coords(this.getX(), this.getY());

		coords.displace(vector);

		return coords;
	}
}
