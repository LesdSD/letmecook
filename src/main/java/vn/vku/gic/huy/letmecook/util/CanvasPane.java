package vn.vku.gic.huy.letmecook.util;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Region;




public class CanvasPane extends Region {

	


	private final Canvas canvas;

	




	public CanvasPane(double width, double height) {
		this.canvas = new Canvas(width, height);
		getChildren().add(canvas);
	}

	



	public GraphicsContext getGraphicsContext2D() {
		return canvas.getGraphicsContext2D();
	}

	


	@Override
	protected void layoutChildren() {
		super.layoutChildren();
		double width = getWidth();
		canvas.setWidth(width);
		double height = getHeight();
		canvas.setHeight(height);
	}
}