package vn.vku.gic.huy.letmecook.util;

import vn.vku.gic.huy.letmecook.gui.Units;




public class Rect extends Coords {

	


	private static final Units INTERACTION_RADIUS_MARGIN = new Units(0.1);

	


	private final Units width;

	


	private final Units height;

	






	public Rect(final Units x, final Units y, final Units width, final Units height) {
		super(x, y);

		assert width.u() >= 0 && height.u() >= 0 : "negative size(s)";

		this.width = width;
		this.height = height;
	}

	



	public Coords asCoords() {
		return new Coords(this.getX(), this.getY());
	}

	



	public Units getLeft() {
		return new Units(this.getX().u() - this.width.u() / 2);
	}

	



	public void setLeft(final Units x) {
		this.setX(new Units(x.u() + this.width.u() / 2));
	}

	



	public Units getTop() {
		return new Units(this.getY().u() - this.height.u() / 2);
	}

	



	public void setTop(final Units y) {
		this.setY(new Units(y.u() + this.height.u() / 2));
	}

	



	public Units getRight() {
		return new Units(this.getLeft().u() + this.width.u());
	}

	



	public void setRight(final Units x) {
		this.setX(new Units(x.u() - this.width.u() / 2));
	}

	



	public Units getBottom() {
		return new Units(this.getTop().u() + this.height.u());
	}

	



	public void setBottom(final Units y) {
		this.setY(new Units(y.u() - this.height.u() / 2));
	}

	



	public Units getWidth() {
		return this.width;
	}

	



	public Units getHeight() {
		return this.height;
	}

	



	public Units getInteractionRadius() {
		return new Units(Math.sqrt(Math.pow(this.width.u(), 2) + Math.pow(this.height.u(), 2)) / 2
			+ INTERACTION_RADIUS_MARGIN.u());
	}

	




	public boolean isInInteractionRadius(Rect subject) {
		double xDistance = Math.abs(this.getX().u() - subject.getX().u());
		double yDistance = Math.abs(this.getY().u() - subject.getY().u());

		if ((xDistance > subject.getWidth().u() / 2 + this.getInteractionRadius().u()) || (yDistance
			> subject.getHeight().u() / 2 + this.getInteractionRadius().u())) {
			return false;
		}

		if (xDistance <= subject.getWidth().u() / 2 || yDistance <= subject.getHeight().u() / 2) {
			return true;
		}

		double cornerDistanceSquared =
			Math.pow(xDistance - subject.getWidth().u() / 2, 2) + Math.pow(
				yDistance - subject.getHeight()
					.u() / 2, 2);

		return cornerDistanceSquared <= Math.pow(this.getInteractionRadius().u(), 2);
	}

	




	public boolean isWithin(Rect object) {
		return this.getRight().u() > object.getLeft().u()
			&& this.getBottom().u() > object.getTop().u()
			&& this.getLeft().u() < object.getRight().u()
			&& this.getTop().u() < object.getBottom().u();
	}

	



	public Rect copy() {
		return new Rect(this.getX(), this.getY(), this.getWidth(), this.getHeight());
	}

	



	@Override
	public String toString() {
		return super.toString() + "," + this.width + "," + this.height;
	}
}
