package vn.vku.gic.huy.letmecook.gui;

import vn.vku.gic.huy.letmecook.util.Images;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;




public class SplashView extends View<BorderPane> {

	



	public SplashView(Stage stage) {
		super(
			stage,
			Views.SPLASH,
			new BorderPane(),
			800d, 600d,
			"Let Me Cook!",
			null,
			null, null, null
		);

		this.pane.setCenter(new ImageView(Images.get(Images.LOGO)));
	}
}
