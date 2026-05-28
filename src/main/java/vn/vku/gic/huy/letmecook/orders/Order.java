package vn.vku.gic.huy.letmecook.orders;

import vn.vku.gic.huy.letmecook.gui.Units;
import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.Resource;
import java.util.Optional;
import java.util.Random;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;




public enum Order {

	HAMBURGER(
		Stack.of(
			Item.BREAD,
			Item.GRILLED_PATTY
		), 0, 35),
	CHEESEBURGER(
		Stack.of(
			Item.BREAD,
			Item.GRILLED_PATTY,
			Item.CHEESE
		), 0, 40),
	DOUBLE_CHEESEBURGER(
		Stack.of(
			Item.BREAD,
			Item.GRILLED_PATTY,
			Item.CHEESE,
			Item.GRILLED_PATTY,
			Item.CHEESE
		), 2, 45),
	CHICKEN_BURGER(
		Stack.of(
			Item.BREAD,
			Item.GRILLED_CHICKEN
		), 0, 35),
	PIZZA_MARGHERITA(
		Stack.of(
			Item.PIZZA_MARGHERITA
		), 2, 50),
	SALAD(
		Stack.of(
			Item.CHOPPED_SALAD,
			Item.TOMATO
		), 0, 35),
	CHICKEN_NUGGETS(
		Stack.of(
			Item.FRIED_CHICKEN_NUGGETS
		), 0, 40),
	DRINK(
		Stack.of(
			Item.DRINK
		), 0, 20),









	
	FRIES(
		Stack.of(
			Item.FRIES
		), 0, 30);

	


	public static final Units SIZE = Item.SIZE;

	


	private static final Random RANDOMIZER = new Random();

	


	private final Stack stack;

	


	private final int markup;

	


	private final int expirationTimeSeconds;

	


	private Image image = null;

	





	Order(final Stack stack, final int markup, final int expirationTimeSeconds) {
		this.stack = stack;
		this.markup = markup;
		this.expirationTimeSeconds = expirationTimeSeconds;
	}

	





	public static Order fromString(String string) throws MalformedException {
		try {
			return Order.valueOf(string);
		} catch (IllegalArgumentException e) {
			throw new MalformedException("bad order");
		}
	}

	




	public static Optional<Order> findByStack(Stack stack) {
		for (var order : Order.values()) {
			if (stack.satisfies(order)) {
				return Optional.of(order);
			}
		}

		return Optional.empty();
	}

	



	public static Order pickRandom() {
		return Order.values()[RANDOMIZER.nextInt(Order.values().length)];
	}

	



	public Stack stack() {
		return this.stack.copy();
	}

	



	public int getPrice() {
		int price = this.markup;
		for (var item : this.stack.toArray()) {
			price += item.price;
		}
		return price;
	}

	



	public int getExpirationTimeSeconds() {
		return this.expirationTimeSeconds;
	}

	




	public void draw(GraphicsContext ctx, Coords coords) {
		if (this.image == null) {
			if (this.stack.toArray().length == 1) {
				this.image = this.stack.toArray()[0].getImage();
			} else {
				this.image = new Image(
					Resource.get("order/" + this.toString().toLowerCase() + ".png"), SIZE.px(),
					SIZE.px(), true, false);
			}
		}
		ctx.drawImage(this.image, coords.getX().px() - SIZE.px() / 2,
			coords.getY().px() - SIZE.px() / 2, SIZE.px(), SIZE.px());
	}

	



	@Override
	public final String toString() {
		return this.name();
	}

	



	public Image getImage() {
		if (this.image == null) {
			this.image = new Image(Resource.get("order/" + this.toString().toLowerCase() + ".png"),
				SIZE.px(), SIZE.px(), true, false);
		}

		return this.image;
	}
}
