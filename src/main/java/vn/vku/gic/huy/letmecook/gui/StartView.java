package vn.vku.gic.huy.letmecook.gui;

import vn.vku.gic.huy.letmecook.client.Client;
import vn.vku.gic.huy.letmecook.util.Fonts;
import vn.vku.gic.huy.letmecook.util.Images;
import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.Messenger;
import vn.vku.gic.huy.letmecook.util.SanitizedName;
import java.util.Optional;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;




class StartView extends View<VBox> {

	



	StartView(Stage stage) {
		super(
			stage,
			Views.START,
			new VBox(),
			"Let Me Cook!",
			Images.get(Images.BACKGROUND),
			null,
			null,
			null
		);

		
		var logo = new ImageView(Images.get(Images.LOGO));
		logo.setPreserveRatio(true);
		logo.setFitHeight(200);

		
		Label subtitle = new Label(
			"Choose a name:");
		subtitle.setWrapText(true);
		subtitle.setFont(Fonts.get(Fonts.UI_PRIMARY));
		subtitle.setStyle("-fx-text-fill: white;");
		subtitle.setPadding(new Insets(0, 0, 0, 0));

		
		var nickname = Controls.textArea(new Units(2.5).px(), new Units(0.4).px(),
			Client.the().getLoginNickname().toString(),
			false, null, SanitizedName::canContain, SanitizedName.MAX_LENGTH);

		
		var start = Controls.primaryButton("Let's Go!", () -> {
			nickname.requestFocus();
			try {
				Client.the().setLoginNickname(
					SanitizedName.createOrThrow(nickname.getText()));
			} catch (MalformedException e) {
				Messenger.warn("Ignored Malformed login nickname");
			}
			Client.the().tryConnect();
		});

		
		var exit = Controls.secondaryButton("Quit Game", () -> {
			Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
			alert.setTitle("Exiting Let Me Cook!");
			alert.setHeaderText(null);
			alert.setContentText("Exit the game?");

			ButtonType exitYesButton = new ButtonType("OK");
			ButtonType exitNoButton = new ButtonType("Cancel", ButtonData.CANCEL_CLOSE);
			alert.getButtonTypes().setAll(exitYesButton, exitNoButton);

			Optional<ButtonType> result = alert.showAndWait();
			if (result.isPresent() && result.orElseThrow() == exitYesButton) {
				System.exit(1);
			}
		});

		var nameAndStartBox = new VBox(25, subtitle, nickname, start);
		nameAndStartBox.setAlignment(Pos.CENTER);

		var buttons = new VBox(50, nameAndStartBox, exit);
		buttons.setAlignment(Pos.CENTER);

		var vbox = new VBox(75, logo, buttons);
		vbox.prefHeightProperty().bind(this.getScene().heightProperty());
		vbox.setAlignment(Pos.CENTER);
		this.pane.getChildren().addAll(vbox);
	}
}
