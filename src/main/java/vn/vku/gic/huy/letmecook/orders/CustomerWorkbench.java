package vn.vku.gic.huy.letmecook.orders;

import vn.vku.gic.huy.letmecook.server.Game;
import vn.vku.gic.huy.letmecook.commands.Command;
import vn.vku.gic.huy.letmecook.commands.GameUpdateWorkbenchCommand;
import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.Identifier;
import vn.vku.gic.huy.letmecook.util.Images;
import java.util.Optional;
import java.util.Random;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;




public class CustomerWorkbench extends Workbench {

	


	public static final int IDLE_COOLDOWN_SECONDS = 2;

	


	public static final int FINISHED_COOLDOWN_SECONDS = 2;

	


	public static final int EXPIRED_COOLDOWN_SECONDS = 3;

	private static final Random random = new Random();

	


	private Order order = null;

	


	private int randomInteger = 0;

	




	public CustomerWorkbench(Identifier identifier, Coords coords) {
		super(identifier, coords);
		this.randomInteger = identifier.hashCode();
	}

	



	public Optional<Order> getOrder() {
		if (this.getState() == State.IDLE) {
			return Optional.empty();
		}

		return Optional.ofNullable(this.order);
	}

	



	public void forceSetOrder(Order order) {
		assert order != null || this.getState() == State.IDLE;

		this.order = order;
	}

	



	@Override
	public Stack peekContents() {
		return this.getOrder().isPresent() ? this.getOrder().orElseThrow().stack() : new Stack();
	}

	



	@Override
	public void forceSetContentsAccordingToState(Stack contents) {
		this.order = contents.isEmpty() ? null : Order.findByStack(contents).orElseThrow();
	}

	


	public void nextRandomInteger() {
		this.randomInteger = CustomerWorkbench.random.nextInt(Images.CUSTOMER_COUNT);
	}

	public void nextRandomInteger(boolean[] unavailableAppearances) {
		assert unavailableAppearances != null;
		assert unavailableAppearances.length == Images.CUSTOMER_COUNT;

		int appearance = CustomerWorkbench.random.nextInt(Images.CUSTOMER_COUNT);
		for (int i = 0; i < Images.CUSTOMER_COUNT; ++i) {
			if (!unavailableAppearances[appearance]) {
				this.randomInteger = appearance;
				return;
			}

			appearance = (appearance + 1) % Images.CUSTOMER_COUNT;
		}

		this.nextRandomInteger();
	}

	public int getRandomInteger() {
		return this.randomInteger;
	}

	public void forceSetRandomInteger(int randomInteger) {
		this.randomInteger = randomInteger;
	}

	




	@Override
	public Stack trade(Stack offer) {
		if (this.getOrder().isPresent() && this.getState() == State.ACTIVE && offer.satisfies(
			order)) {
			this.forceSetState(State.FINISHED);
			this.ticksUntilStateChange.set(FINISHED_COOLDOWN_SECONDS * Game.TPS);

			return new Stack();
		}

		return offer;
	}

	



	@Override
	public final double getTimeFraction() {
		Order order = this.order;
		if (order == null) {
			return 0;
		}

		double total = Game.TPS * switch (this.getState()) {
			case IDLE, FINISHED, EXPIRED -> 0;
			case ACTIVE -> order.getExpirationTimeSeconds();
		};

		return Math.min(total, Math.max(0.01, 1d * this.ticksUntilStateChange.get() / total));
	}

	


	@Override
	final void computeSurfaceImages() {
	}

	@Override
	final void drawProgress(GraphicsContext ctx) {
		double timeFraction = this.getTimeFraction();

		if (this.getState() == State.ACTIVE) {
			ctx.setFill(
				new Color(1 - timeFraction, 0, 0,
					(1 - timeFraction) * 0.5));
			ctx.fillRect(this.getRect().getLeft().px(), this.getRect().getTop().px(),
				SIZE.px() * timeFraction, SIZE.px());
		}
	}

	@Override
	final void drawContents(GraphicsContext ctx) {
		ctx.setGlobalAlpha(switch (this.getState()) {
			case FINISHED -> 1;
			case EXPIRED -> 0;
			default -> 0.6;
		});

		super.drawContents(ctx);

		ctx.setGlobalAlpha(1);

		if (this.getState() == State.IDLE) {
			return;
		}

		Image face = null;
		if (this.getOrder().isPresent()) {
			face = Images.customer(this.randomInteger, this.getState() == State.EXPIRED);
		}
		ctx.drawImage(face, this.getRect().getX().px() - SIZE.px() / 2,
			this.getRect().getY().px() - SIZE.px() * 1.5, SIZE.px(), SIZE.px());
	}

	@Override
	public Command[] representedAsCommands() {
		return new Command[]{new GameUpdateWorkbenchCommand(this.getIdentifier(), this.getState(),
			this.peekContents(), this.ticksUntilStateChange.get(), this.getRandomInteger())};
	}
}
