package vn.vku.gic.huy.letmecook.gui;




public record Units(double u) {

	


	private static final double PRECISION = 1e5;

	


	private static double scale = 0;

	



	public Units(double u) {
		this.u = Math.round(PRECISION * u) / PRECISION;
	}

	



	private static double scale() {
		return Units.scale;
	}

	



	public static void scale(final double scale) {
		Units.scale = scale;
	}

	



	public double px() {
		return this.u() * Units.scale();
	}

	@Override
	



	public String toString() {
		return String.valueOf(this.u);
	}
}
