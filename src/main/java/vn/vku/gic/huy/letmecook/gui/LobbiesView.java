package vn.vku.gic.huy.letmecook.gui;

import vn.vku.gic.huy.letmecook.client.Client;
import vn.vku.gic.huy.letmecook.server.Actor;
import vn.vku.gic.huy.letmecook.server.Lobby;
import vn.vku.gic.huy.letmecook.util.Fonts;
import vn.vku.gic.huy.letmecook.util.Images;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;




class LobbiesView extends View<BorderPane> {

	


	private final Label welcome;

	private final Map<Actor, Label> actorLabelMap = new HashMap<>();

	


	private final VBox actorList;

	


	private final VBox lobbyList;

	



	private final Map<Lobby, Button> lobbyNodeMap = new HashMap<>();

	private final Map<Lobby, Boolean> lobbyGameIsRunningMap = new HashMap<>();

	



	LobbiesView(Stage stage) {
		super(
			stage,
			Views.LOBBIES,
			new BorderPane(),
			"Let Me Cook!",
			Images.get(Images.BACKGROUND),
			Images.LEAVE,
			() -> Client.the().tryDisconnect(),
			"Disconnect"
		);

		

		var leftHandSide = new VBox();
		leftHandSide.setPrefWidth(this.getCenterWidth() / 2);
		leftHandSide.setPadding(new Insets(100));

		this.welcome = new Label();
		welcome.setWrapText(true);
		welcome.prefWidthProperty().bind(leftHandSide.widthProperty());
		welcome.setFont(Fonts.get(Fonts.UI_TITLE));
		welcome.setStyle("-fx-text-fill: white;");
		welcome.setPadding(new Insets(0, 0, 50, 0));

		Label introduction = new Label(
			"Welcome to Let Me Cook! Use the sidebar to your left to change your nickname, navigate through menus, and access additional information. To start playing, create a new lobby or join an existing one.\n\nIf this is your first time here, check out the tutorial to learn the basics:");
		introduction.setWrapText(true);
		introduction.prefWidthProperty().bind(leftHandSide.widthProperty());
		introduction.setFont(Fonts.get(Fonts.UI_PRIMARY));
		introduction.setStyle("-fx-text-fill: white;");
		introduction.setPadding(new Insets(0, 0, 50, 0));

		var tutorial = Controls.primaryButton("Play Tutorial",
			() -> ClientGUI.changeRequestedView(Views.TUTORIAL));
		var tutorialBox = new HBox(tutorial);
		tutorialBox.setAlignment(Pos.CENTER);

		Label online = new Label("Online:");
		online.setFont(Fonts.get(Fonts.UI_PRIMARY));
		online.setStyle("-fx-text-fill: white;");
		online.setPadding(new Insets(50, 0, 25, 0));

		this.actorList = new VBox(10);

		leftHandSide.getChildren()
			.addAll(this.welcome, introduction, tutorialBox, online, this.actorList);
		leftHandSide.setAlignment(Pos.TOP_LEFT);

		

		var rightHandSide = new VBox();
		rightHandSide.setPrefWidth(this.getCenterWidth() / 2);
		rightHandSide.setPadding(new Insets(100));

		Label lobbies = new Label("Get to cooking!");
		lobbies.setWrapText(true);
		lobbies.prefWidthProperty().bind(leftHandSide.widthProperty());
		lobbies.setFont(Fonts.get(Fonts.UI_TITLE));
		lobbies.setStyle("-fx-text-fill: white;");
		lobbies.setPadding(new Insets(0, 0, 50, 0));

		var open = Controls.primaryButton("New Lobby...", () -> ClientGUI.the().showLobbyDialog());
		open.setPadding(new Insets(0, 0, 50, 0));

		Label openLobbies = new Label("Open lobbies:");
		openLobbies.setWrapText(true);
		openLobbies.prefWidthProperty().bind(leftHandSide.widthProperty());
		openLobbies.setFont(Fonts.get(Fonts.UI_PRIMARY));
		openLobbies.setStyle("-fx-text-fill: white;");
		openLobbies.setPadding(new Insets(0, 0, 25, 0));

		this.lobbyList = new VBox(5);

		rightHandSide.getChildren().addAll(lobbies, open, openLobbies, this.lobbyList);
		rightHandSide.setAlignment(Pos.TOP_CENTER);

		

		this.pane.setCenter(new HBox(leftHandSide, rightHandSide));

		var superOnKeyReleased = this.scene.getOnKeyReleased();
		this.scene.setOnKeyReleased(event -> {
			if (event.getCode() == KeyCode.O) {
				ClientGUI.the().showLobbyDialog();
			}
			superOnKeyReleased.handle(event);
		});
	}

	


	@Override
	void draw() {
		if (Client.the().hasOwnActor() && Client.the().getOwnActor().record().isPresent()) {
			this.welcome.setText(
				"Welcome, " + Client.the().getOwnActor().record().orElseThrow().getNickname()
					+ "!");
		}

		
		var actors = Client.the().getActors();

		
		this.actorLabelMap.keySet().retainAll(List.of(actors));

		for (var actor : actors) {
			var recordOrEmpty = actor.record();
			if (recordOrEmpty.isEmpty()) {
				continue;
			}

			Label name = this.actorLabelMap.get(actor);

			
			if (name == null) {
				name = new Label();
				name.setFont(Fonts.get(Fonts.UI_PRIMARY));
				name.setTextFill(Color.WHITE);

				this.actorLabelMap.put(actor, name);
				this.actorList.getChildren().add(name);
			}

			
			if (!name.getText().equals(recordOrEmpty.get().getNickname())) {
				name.setText(recordOrEmpty.get().getNickname());
			}
		}
		this.actorList.getChildren().retainAll(this.actorLabelMap.values());
		this.actorList.setAlignment(Pos.CENTER);

		
		var lobbies = Client.the().getLobbies();

		
		this.lobbyNodeMap.keySet().retainAll(List.of(lobbies));
		this.lobbyGameIsRunningMap.keySet().retainAll(List.of(lobbies));

		for (var lobby : lobbies) {
			var existingNode = lobbyNodeMap.get(lobby);

			int nodeIndex = -1; 			
			if (existingNode != null) {
				var gameStateHasChanged = lobby.gameIsRunning() != lobbyGameIsRunningMap.get(lobby);

				if (gameStateHasChanged) {
					
					nodeIndex = this.lobbyList.getChildren().indexOf(existingNode);
				} else {
					
					continue;
				}
			}

			
			boolean gameIsRunning = lobby.gameIsRunning();
			lobbyGameIsRunningMap.put(lobby, gameIsRunning);
			var join = Controls.bigButton(
				gameIsRunning ? Images.LOBBY_BUTTON_ACTIVE : Images.LOBBY_BUTTON_IDLE,
				-10,
				lobby.getName(), () -> {
					Client.the().tryJoinLobby(lobby.getName());
				});
			lobbyNodeMap.put(lobby, join);

			
			if (nodeIndex == -1) {
				this.lobbyList.getChildren().add(join);
			} else {
				this.lobbyList.getChildren().set(nodeIndex, join);
			}
		}
		this.lobbyList.getChildren().retainAll(this.lobbyNodeMap.values());
		this.lobbyList.setAlignment(Pos.CENTER);
	}
}
