package vn.vku.gic.huy.letmecook.gui;

import vn.vku.gic.huy.letmecook.client.Client;
import vn.vku.gic.huy.letmecook.util.Images;
import javafx.stage.Stage;




public class GameView extends KitchenView {

	



	public GameView(Stage stage) {
		super(
			stage,
			Views.GAME,
			Images.LEAVE,
			() -> Client.the().tryLeaveLobby(),
			"Leave Game"
		);

		var superOnKeyReleased = this.scene.getOnKeyReleased();
		this.scene.setOnKeyReleased(event -> {
			switch (event.getCode()) {
				case E, SPACE -> {
					Client.the().tryInteract();
				}
			}

			superOnKeyReleased.handle(event);
		});
	}
}
