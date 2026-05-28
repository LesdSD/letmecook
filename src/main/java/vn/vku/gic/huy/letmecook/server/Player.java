package vn.vku.gic.huy.letmecook.server;

import vn.vku.gic.huy.letmecook.client.Client;
import vn.vku.gic.huy.letmecook.commands.Command;
import vn.vku.gic.huy.letmecook.commands.PlayerHoldingCommand;
import vn.vku.gic.huy.letmecook.commands.PlayerPositionCommand;
import vn.vku.gic.huy.letmecook.gui.Units;
import vn.vku.gic.huy.letmecook.orders.Stack;
import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.Fonts;
import vn.vku.gic.huy.letmecook.util.Rect;
import vn.vku.gic.huy.letmecook.util.Resource;
import java.util.HashMap;
import java.util.Map;
import javafx.geometry.VPos;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

public class Player {

	


	public static final Units SIZE = new Units(0.75);

	


	public static final Coords SPAWN = new Coords(new Units(Game.WIDTH.u() / 2), new Units(4));

	


	private static Map<Facing, Image[]> characterImages = null;

	


	private static Map<Facing, Image[]> monkeyImages = null;

	


	private final Rect rect;

	


	private final Coords realCoords;

	


	private final Coords previousCoords;

	


	private volatile Stack holding = new Stack();

	


	private Facing facing = Facing.SOUTH;

	


	private boolean moving = false;

	


	public Player() {
		this(new Coords(SPAWN.getX(), SPAWN.getY()));
	}

	



	public Player(Coords coords) {
		this.realCoords = new Coords(coords.getX(), coords.getY());
		this.previousCoords = new Coords(this.getRealCoords().getX(), this.getRealCoords().getY());
		this.rect = new Rect(this.getRealCoords().getX(), this.getRealCoords().getY(),
			SIZE, SIZE);
	}

	



	public Rect getRect() {
		return this.rect;
	}

	



	public Coords getRealCoords() {
		return this.realCoords;
	}

	



	public Coords getPreviousCoords() {
		return this.previousCoords;
	}

	



	public Stack getHolding() {
		return this.holding;
	}

	



	public void setHolding(Stack holding) {
		assert holding != null;

		this.holding = holding;
	}

	



	public void setFacing(Facing facing) {
		assert facing != null;

		this.facing = facing;
	}

	



	public void setMoving(boolean moving) {
		this.moving = moving;
	}

	




	public final void draw(GraphicsContext ctx, String name) {
		
		final int frameCount = 3;
		if (characterImages == null) {
			characterImages = new HashMap<>();
			monkeyImages = new HashMap<>();
			for (var direction : Facing.values()) {
				var frames = new Image[frameCount];
				var monkeyFrames = new Image[frameCount];

				for (int i = 0; i < frameCount; ++i) {
					frames[i] = new Image(Resource.get("player/" + direction + "_" + i + ".png"),
						this.getRect().getWidth().px(), this.getRect().getHeight().px(), true,
						false);
					monkeyFrames[i] = new Image(
						Resource.get("monkey/ape_" + direction + "_" + i + ".png"),
						this.getRect().getWidth().px(), this.getRect().getHeight().px(), true,
						false);
				}
				characterImages.put(direction, frames);
				monkeyImages.put(direction, monkeyFrames);
			}
		}

		
		int frame =
			!this.moving ? 0
				: switch ((int) (System.currentTimeMillis() / 100 % (frameCount + 1))) {
					case 1 -> 1;
					case 3 -> 2;
					default -> 0;
				};
		Image image = (name.equals("Monkey") ? monkeyImages : characterImages).get(
			this.facing)[frame];
		if (!name.equals(Client.the().getOwnActor().record().orElseThrow().getNickname())) {
			ctx.setGlobalAlpha(0.5);
		}
		ctx.drawImage(image, this.getRect().getLeft().px(),
			this.getRect().getTop().px(), this.getRect().getWidth().px(), this.getRect().getHeight()
				.px());
		ctx.setGlobalAlpha(1);

		
		this.getHolding().draw(ctx, new Coords(this.getRect().getX(), this.getRect().getTop()));

		
		ctx.setTextAlign(TextAlignment.CENTER);
		ctx.setTextBaseline(VPos.TOP);
		ctx.setFont(Fonts.get(Fonts.GAME_NICKNAME));
		ctx.setFill(Color.BLACK);
		ctx.fillText(name, this.getRect().getX().px(), this.getRect().getBottom().px());
	}

	




	public Command positionRepresentedAsCommand(Actor actor) {
		return Command.withSubject(actor.getIdentifier(),
			new PlayerPositionCommand(this.getRect().asCoords()));
	}

	




	public Command holdingRepresentedAsCommand(Actor actor) {
		return Command.withSubject(actor.getIdentifier(),
			new PlayerHoldingCommand(this.getHolding()));
	}

	




	public Command[] representedAsCommands(Actor actor) {
		return new Command[]{
			this.positionRepresentedAsCommand(actor),
			this.holdingRepresentedAsCommand(actor)
		};
	}

	


	public enum Facing {
		NORTH, NORTHEAST, EAST, SOUTHEAST, SOUTH, SOUTHWEST, WEST, NORTHWEST;

		@Override
		



		public String toString() {
			return this.name().toLowerCase();
		}
	}
}
