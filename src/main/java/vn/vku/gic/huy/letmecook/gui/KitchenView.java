package vn.vku.gic.huy.letmecook.gui;

import vn.vku.gic.huy.letmecook.client.Client;
import vn.vku.gic.huy.letmecook.orders.Workbench;
import vn.vku.gic.huy.letmecook.server.Actor;
import vn.vku.gic.huy.letmecook.server.Game;
import vn.vku.gic.huy.letmecook.server.Player;
import vn.vku.gic.huy.letmecook.server.Player.Facing;
import vn.vku.gic.huy.letmecook.util.CanvasPane;
import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.Fonts;
import vn.vku.gic.huy.letmecook.util.Images;
import vn.vku.gic.huy.letmecook.util.Vector;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;




public abstract class KitchenView extends View<BorderPane> {

	



	public final Map<KeyCode, Boolean> keys = new ConcurrentHashMap<>();

	


	private final GraphicsContext gc;

	


	private Game game;

	






	KitchenView(Stage stage, Views view, Images returnButtonIcon, Runnable returnButtonAction,
		String returnButtonLabel) {
		super(
			stage,
			view,
			new BorderPane(),
			800d, 600d,
			"Let Me Cook!",
			Images.get(Images.BACKGROUND),
			returnButtonIcon,
			returnButtonAction,
			returnButtonLabel
		);

		this.game =
			Client.the().getOwnActor().member().isPresent() ? Client.the().getOwnActor().member()
				.orElseThrow().getLobby().game()
				.orElseThrow() : null;

		CanvasPane canvas = new CanvasPane(Game.WIDTH.px(), Game.HEIGHT.px());
		this.gc = canvas.getGraphicsContext2D();
		HBox canvasBox = new HBox();
		canvasBox.setAlignment(Pos.CENTER);
		canvasBox.setPrefWidth(this.getCenterWidth());
		canvasBox.getChildren().add(canvas);
		this.pane.setCenter(canvasBox);

		this.scene.setOnKeyPressed(event -> this.keys.put(event.getCode(), true));

		var superOnKeyReleased = this.scene.getOnKeyReleased();
		this.scene.setOnKeyReleased(event -> {
			this.keys.put(event.getCode(), false);

			superOnKeyReleased.handle(event);
		});
	}

	



	public Game getGame() {
		return this.game;
	}

	



	public void setGame(Game game) {
		this.game = game;
	}

	


	private void drawFloor() {
		gc.drawImage(Images.get(Images.FLOOR), 0, 0, Game.WIDTH.px(), Game.HEIGHT.px());
	}

	


	private void drawHeader() {
		this.gc.setTextBaseline(VPos.CENTER);

		
		if (Client.the().getOwnActor().member().isPresent() && Client.the().getOwnActor().member()
			.orElseThrow().player().isEmpty()) {
			this.gc.setTextAlign(TextAlignment.LEFT);
			this.gc.setFont(Fonts.get(Fonts.GAME_SUBTITLE));
			this.gc.setFill(Color.DARKGRAY);
			this.gc.fillText("Spectating", Workbench.SIZE.px(), Workbench.SIZE.px() / 1.75);
		}

		
		int ticks = this.game.ticksUntilGameOver.get();
		int minutes = Math.max(0, ticks / Game.TPS / 60);
		int seconds = Math.max(0, ticks / Game.TPS % 60);

		this.gc.setTextAlign(TextAlignment.CENTER);
		this.gc.setFont(Fonts.get(Fonts.GAME_TITLE));
		this.gc.setFill(Color.SILVER);
		this.gc.fillText(String.format("%02d:%02d", minutes, seconds),
			Game.WIDTH.px() / 2, Workbench.SIZE.px() / 2.25);

		
		this.gc.setTextAlign(TextAlignment.RIGHT);
		this.gc.setFont(Fonts.get(Fonts.GAME_TITLE));
		this.gc.setFill(Color.GREEN);
		this.gc.fillText(String.valueOf(this.game.getScore()),
			Game.WIDTH.px() - Workbench.SIZE.px(),
			Workbench.SIZE.px() / 2.25);
	}

	


	@Override
	void draw() {
		drawFloor();

		drawHeader();

		
		for (Workbench workbench : this.game.workbenches) {
			workbench.draw(this.gc);
		}

		
		for (Actor actor : this.game.getLobby().getActors()) {
			if (this.game.getTutorialPlayer() == null
				&& actor.member().orElseThrow().player().isEmpty()) {
				continue;
			}

			Player player;
			if (this.game.getTutorialPlayer() != null) {
				player = this.game.getTutorialPlayer();
			} else {
				player = actor.member().orElseThrow().player().orElseThrow();
			}

			
			if (!actor.getIdentifier().equals(Client.the().getOwnIdentifier())) {
				final double framesPerPositionTick = 1d * ClientGUI.FPS / Game.POSITION_TPS;
				final double framesPerTick = 1d * ClientGUI.FPS / Game.TPS;
				final double unitsPerFrame = Game.UNITS_PER_TICK.u() / framesPerTick;
				final double unitsPerPositionTick = unitsPerFrame * framesPerPositionTick;
				final double unitsMoved = Coords.distance(player.getPreviousCoords(),
					player.getRealCoords()).u();
				final double speedMultiplier = Math.max(0.5d, unitsMoved / unitsPerPositionTick);
				final double unitsAbleToMove = speedMultiplier * unitsPerFrame;

				final Vector displacement = Vector.between(player.getRect(),
						player.getRealCoords())
					.withMagnitude(new Units(unitsAbleToMove));

				if (unitsAbleToMove >= Coords.distance(player.getRect(),
						player.getRealCoords())
					.u()) {
					player.getRect().setX(player.getRealCoords().getX());
					player.getRect().setY(player.getRealCoords().getY());
				} else {
					player.getRect().displace(displacement);
				}

			}

			
			double vx, vy;
			if (actor.getIdentifier().equals(Client.the().getOwnIdentifier())) {
				vx =
					(keys.getOrDefault(KeyCode.D, false) ? 1 : 0) - (
						keys.getOrDefault(KeyCode.A, false)
							? 1 : 0);
				vy =
					(keys.getOrDefault(KeyCode.S, false) ? 1 : 0) - (
						keys.getOrDefault(KeyCode.W, false)
							? 1 : 0);
			} else {
				var displacement = Vector.between(player.getPreviousCoords(),
					player.getRealCoords());
				vx = displacement.getX().u();
				vy = displacement.getY().u();
			}

			Facing facing = null;
			if (vy < 0 && vx == 0) {
				facing = Facing.NORTH;
			}
			if (vy < 0 && vx > 0) {
				facing = Facing.NORTHEAST;
			}
			if (vy == 0 && vx > 0) {
				facing = Facing.EAST;
			}
			if (vy > 0 && vx > 0) {
				facing = Facing.SOUTHEAST;
			}
			if (vy > 0 && vx == 0) {
				facing = Facing.SOUTH;
			}
			if (vy > 0 && vx < 0) {
				facing = Facing.SOUTHWEST;
			}
			if (vy == 0 && vx < 0) {
				facing = Facing.WEST;
			}
			if (vy < 0 && vx < 0) {
				facing = Facing.NORTHWEST;
			}

			if (facing != null) {
				player.setFacing(facing);
				player.setMoving(true);
			} else {
				player.setMoving(false);
			}

			player.draw(this.gc, actor.record().orElseThrow().getNickname());
		}

	}
}
