package vn.vku.gic.huy.letmecook.orders;

import vn.vku.gic.huy.letmecook.commands.Command;
import vn.vku.gic.huy.letmecook.commands.GameUpdateWorkbenchCommand;
import vn.vku.gic.huy.letmecook.gui.Units;
import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.Identifier;
import vn.vku.gic.huy.letmecook.util.Rect;
import vn.vku.gic.huy.letmecook.util.Vector;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public abstract class Workbench {

	


	public static final Units SIZE = new Units(1);

	


	public final AtomicInteger ticksUntilStateChange = new AtomicInteger(0);

	



	final Map<State, Image> surfaceImages = new HashMap<>();

	


	private final Identifier identifier;

	


	private final Rect rect;

	


	int gameScoreAtLastUpdate = 0;

	


	private volatile State state = State.IDLE;

	




	public Workbench(Identifier identifier, Coords coords) {
		this.identifier = identifier;
		this.rect = new Rect(coords.getX(), coords.getY(), SIZE, SIZE);
	}

	



	public final Identifier getIdentifier() {
		return this.identifier;
	}

	



	public final Rect getRect() {
		return this.rect;
	}

	



	public final State getState() {
		return this.state;
	}

	



	public final void forceSetState(State state) {
		this.state = state;
	}

	



	public abstract Stack peekContents();

	



	public final void setGameScoreAtLastUpdate(int score) {
		this.gameScoreAtLastUpdate = score;
	}

	



	public abstract void forceSetContentsAccordingToState(Stack contents);

	




	public abstract Stack trade(Stack offer);

	



	public double getTimeFraction() {
		return 0;
	}

	


	abstract void computeSurfaceImages();

	



	void drawProgress(GraphicsContext ctx) {
	}

	



	void drawContents(GraphicsContext ctx) {
		this.peekContents().draw(ctx,
			this.getRect().asCoords().displaced(new Vector(new Units(0), new Units(-0.25))));
	}

	



	public final void draw(GraphicsContext ctx) {
		this.computeSurfaceImages();

		
		Image surface = surfaceImages.getOrDefault(this.getState(), surfaceImages.get(null));
		ctx.drawImage(surface, rect.getLeft().px(), rect.getTop().px(), SIZE.px(), SIZE.px());

		
		this.drawContents(ctx);

		
		this.drawProgress(ctx);

	}

	



	public Command[] representedAsCommands() {
		return new Command[]{new GameUpdateWorkbenchCommand(this.getIdentifier(), this.getState(),
			this.peekContents(), this.ticksUntilStateChange.get())};
	}
}
