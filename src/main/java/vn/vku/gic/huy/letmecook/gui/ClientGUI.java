package vn.vku.gic.huy.letmecook.gui;

import vn.vku.gic.huy.letmecook.client.Client;
import vn.vku.gic.huy.letmecook.server.Game;
import vn.vku.gic.huy.letmecook.util.Fonts;
import vn.vku.gic.huy.letmecook.util.Images;
import vn.vku.gic.huy.letmecook.util.Schedule;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Screen;
import javafx.stage.Stage;




public class ClientGUI extends Application {

	


	public static final int FPS = 30;

	private static final AtomicBoolean viewChanged = new AtomicBoolean(true);

	private static final AtomicBoolean popUpViewChanged = new AtomicBoolean(false);

	


	private static volatile ClientGUI the;

	


	private static volatile Views requestedView = Views.START;

	


	private static volatile Views requestedPopUpView = null;

	


	public double width = 0;

	


	public double height = 0;

	


	private View<?> popUpView = null;

	


	private int frame = 0;

	


	private volatile View<?> activeView = null;

	


	private Stage stage;

	


	public ClientGUI() {
		assert !ClientGUI.exists();
	}

	



	public static ClientGUI the() {
		assert ClientGUI.exists() : "clientgui not initialized";

		return ClientGUI.the;
	}

	



	public static boolean exists() {
		return ClientGUI.the != null;
	}

	



	public static void changeRequestedView(Views requestedView) {
		ClientGUI.requestedView = requestedView;
		ClientGUI.viewChanged.set(true);
	}

	



	public static void changeRequestedPopUpView(Views requestedPopUpView) {
		ClientGUI.requestedPopUpView = requestedPopUpView;
		ClientGUI.popUpViewChanged.set(true);
	}

	



	public View<?> getActiveView() {
		return activeView;
	}

	



	public View<?> getPopUpView() {
		return popUpView;
	}

	



	private void setPopUpView(View<?> popUpview) {
		this.popUpView = popUpview;
	}

	



	void runLater(Runnable runnable) {
		if (ClientGUI.exists()) {
			Platform.runLater(runnable);
		}
	}

	



	@Override
	public void start(Stage stage) {
		ClientGUI.the = this;

		Fonts.SCALE = this.getFontScale();

		
		this.stage = stage;
		this.stage.setOnCloseRequest(event -> System.exit(1));
		this.stage.getIcons().add(Images.get(Images.ICON));

		
		var splashView = new SplashView(this.stage);
		this.setView(splashView);
		splashView.select();
		this.fitStageToScreen();
		this.stage.show();
		this.fitStageToScreen();
		this.scaleUnits();
		Platform.runLater(() -> {
			this.fitStageToScreen();
			this.scaleUnits();
		});

		
		this.stage.widthProperty()
			.addListener((observable, oldValue, newValue) -> this.scaleUnits());
		this.stage.heightProperty()
			.addListener((observable, oldValue, newValue) -> this.scaleUnits());
		Schedule.atFixedRate(this::draw, 1000 / FPS, "draw");
	}

	


	private void fitStageToScreen() {
		Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
		this.stage.setMaximized(false);
		this.stage.setX(bounds.getMinX());
		this.stage.setY(bounds.getMinY());
		this.stage.setWidth(bounds.getWidth());
		this.stage.setHeight(bounds.getHeight());
	}

	



	private double getFontScale() {
		double scale = Screen.getPrimary().getVisualBounds().getHeight() / 600d;
		return Math.max(1d, Math.min(2d, scale));
	}

	



	private void setView(View<?> view) {
		this.activeView = view;
	}

	


	private void scaleUnits() {
		if (this.getActiveView() == null) {
			return;
		}

		this.refreshLayoutMetrics();

		double maxGameWidth =
			this.width - this.getActiveView().getSidebarWidth() - this.getActiveView()
				.getChatWidth();
		if (maxGameWidth > this.height) {
			Units.scale(this.height / Game.HEIGHT.u());
		} else {
			Units.scale(maxGameWidth / Game.WIDTH.u());
		}
	}

	


	private void refreshLayoutMetrics() {
		double measuredWidth = 0;
		double measuredHeight = 0;

		if (this.getActiveView() != null) {
			measuredWidth = this.getActiveView().getScene().getWidth();
			measuredHeight = this.getActiveView().getScene().getHeight();
		}

		if (this.stage != null) {
			double stageWidth = this.stage.getWidth();
			double stageHeight = this.stage.getHeight();

			if (stageWidth > 0) {
				measuredWidth = Math.max(measuredWidth, stageWidth);
			}
			if (stageHeight > 0) {
				measuredHeight = Math.max(measuredHeight, stageHeight);
			}
		}

		Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
		this.width = measuredWidth > 0 ? measuredWidth : bounds.getWidth();
		this.height = measuredHeight > 0 ? measuredHeight : bounds.getHeight();
	}

	






	public void addMessage(String color, String author, String recipient, String message) {
		if (activeView != null) {
			this.runLater(() -> activeView.addMessage(color, author, recipient, message));
		}
	}

	



	private Object draw() {
		this.frame = (this.frame + 1) % FPS;

		boolean isZeroFrame = this.frame == 0;

		this.runLater(() -> {
			boolean viewChanged = ClientGUI.viewChanged.getAndSet(false);
			if (viewChanged) {
				this.refreshLayoutMetrics();
				this.setView(switch (requestedView) {
					case START -> new StartView(this.stage);
					case LOBBIES -> new LobbiesView(this.stage);
					case TUTORIAL -> new TutorialView(this.stage);
					case LOBBY -> new LobbyView(this.stage);
					case GAME -> new GameView(this.stage);
					default -> null;
				});
			}

			boolean popUpViewChanged = ClientGUI.popUpViewChanged.getAndSet(false);
			if (popUpViewChanged) {
				this.setPopUpView(requestedPopUpView == null ? null : switch (requestedPopUpView) {
					case HIGHSCORES -> new HighscoresView(stage);
					case RECIPES -> new RecipesView(stage);
					default -> null;
				});
			}

			if (popUpViewChanged && popUpView != null) {
				this.popUpView.select();
				this.scaleUnits();
			} else if (popUpView == null && (viewChanged) || popUpViewChanged) {
				this.activeView.select();
				this.scaleUnits();
			}

			if (this.popUpView != null && (popUpViewChanged || isZeroFrame)) {
				this.popUpView.draw();
			} else if (viewChanged || isZeroFrame || this.activeView instanceof KitchenView) {
				this.activeView.draw();
			}
		});

		return null;
	}

	






	public void showAlert(AlertType type, String title, String message, boolean wait) {
		Alert alert = new Alert(type);

		alert.setTitle(title);
		alert.setHeaderText(null);
		alert.setContentText(message);
		alert.getDialogPane().lookup(".content.label")
			.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-text-fill: #333333;");

		this.showAlert(alert, wait);
	}

	




	public void showAlert(Alert alert, boolean wait) {
		assert Thread.currentThread().getName().equals("JavaFX Application Thread");

		DialogPane alertPane = alert.getDialogPane();
		Stage alertStage = (Stage) alertPane.getScene().getWindow();
		alertStage.getIcons().add(Images.get(Images.ICON));
		if (alertPane.getButtonTypes().get(0) == ButtonType.OK) {
			alertStage.close();
		}

		if (wait) {
			alert.showAndWait();
		} else {
			alert.show();
		}
	}

	


	public void showNicknameDialog() {
		TextInputDialog nicknameDialog = new TextInputDialog();

		nicknameDialog.setTitle("Choose a new nickname");
		nicknameDialog.setHeaderText(null);
		nicknameDialog.setContentText("Please enter your nickname:");

		DialogPane dialogPane = nicknameDialog.getDialogPane();
		dialogPane.setGraphic(new ImageView(Images.get(Images.ICON)));
		Stage dialogStage = (Stage) dialogPane.getScene().getWindow();
		dialogStage.getIcons().add(Images.get(Images.ICON));

		nicknameDialog.showAndWait().ifPresent(result -> {
			if (!result.isEmpty()) {
				Client.the().tryNickname(result);
			} else {
				Alert alert = new Alert(Alert.AlertType.ERROR);
				alert.setTitle("Invalid nickname");
				alert.setHeaderText(null);
				alert.setContentText("Invalid nickname! Please enter a valid nickname!");

				this.showAlert(alert, false);
			}
		});
	}

	


	public void showWhisperDialog() {
		List<String> nicknames = new ArrayList<>();
		for (var actor : Client.the().getActors()) {
			nicknames.add(actor.record().orElseThrow().getNickname());
		}

		
		ChoiceBox<String> nicknameChoiceBox = new ChoiceBox<>();
		nicknameChoiceBox.getItems().addAll(nicknames);

		
		Dialog<String> whisperDialog = new Dialog<>();
		whisperDialog.setTitle("Whisper Chat");
		whisperDialog.setHeaderText("Enter a Whisper Message");

		
		DialogPane dialogPane = whisperDialog.getDialogPane();
		dialogPane.setGraphic(new ImageView(Images.get(Images.ICON)));
		Stage dialogStage = (Stage) dialogPane.getScene().getWindow();
		dialogStage.getIcons().add(Images.get(Images.ICON));

		
		TextArea whisperInputField = new TextArea();
		whisperInputField.setPromptText("Type your message here...");

		
		VBox dialogContent = new VBox(10);
		dialogContent.setPadding(new Insets(10));
		dialogContent.getChildren()
			.addAll(new Label("Select recipient"), nicknameChoiceBox, whisperInputField);
		whisperDialog.getDialogPane().setContent(dialogContent);

		
		ButtonType sendButtonType = new ButtonType("Send", ButtonBar.ButtonData.OK_DONE);
		whisperDialog.getDialogPane().getButtonTypes()
			.addAll(sendButtonType, ButtonType.CANCEL);

		
		whisperDialog.setResultConverter(dialogButton -> {
			if (dialogButton == sendButtonType) {
				return nicknameChoiceBox.getValue();
			}
			return null;
		});

		
		Optional<String> result = whisperDialog.showAndWait();
		result.ifPresent(recipient -> {
			String message = whisperInputField.getText().trim();
			if (!message.isEmpty()) {
				Client.the().tryWhisperViaNickname(recipient, message);
			}
		});
	}

	


	public void showYellDialog() {
		
		Dialog<String> globalDialog = new Dialog<>();
		globalDialog.setTitle("Global Chat");
		globalDialog.setHeaderText("Talk with other Kitchens!");

		
		DialogPane globalPane = globalDialog.getDialogPane();
		globalPane.setGraphic(new ImageView(Images.get(Images.ICON)));
		Stage globalStage = (Stage) globalPane.getScene().getWindow();
		globalStage.getIcons().add(Images.get(Images.ICON));

		
		TextArea globalInputField = new TextArea();
		globalInputField.setPromptText("Type your message here...");

		
		VBox globalDialogContent = new VBox(10);
		globalDialogContent.setPadding(new Insets(10));
		globalDialogContent.getChildren()
			.addAll(new Label("Enter a Global Message"), globalInputField);
		globalDialog.getDialogPane().setContent(globalDialogContent);

		
		ButtonType sendButtonType = new ButtonType("Send", ButtonData.OK_DONE);
		globalDialog.getDialogPane().getButtonTypes().addAll(sendButtonType, ButtonType.CANCEL);

		
		Optional<String> resultOptional = globalDialog.showAndWait();
		if (resultOptional.isPresent()) {
			String message = globalInputField.getText().trim();
			if (!message.isEmpty()) {
				Client.the().tryYell(message);
			}
		}
	}

	


	public void showLobbyDialog() {
		TextInputDialog dialog = new TextInputDialog();
		dialog.setTitle("New lobby");
		dialog.setHeaderText(null);
		dialog.setContentText("Please enter a name for your lobby:");

		DialogPane dialogPane = dialog.getDialogPane();
		Stage dialogStage = (Stage) dialogPane.getScene().getWindow();
		dialogPane.setGraphic(new ImageView(Images.get(Images.ICON)));
		dialogStage.getIcons().add(Images.get(Images.ICON));

		dialog.showAndWait().ifPresent(result -> {
			if (!result.isEmpty()) {
				if (Client.the().getOwnActor().member().isEmpty()) {
					Client.the().tryOpenLobby(result);
				}
			}
		});
	}
}
