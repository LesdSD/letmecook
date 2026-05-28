package vn.vku.gic.huy.letmecook.orders;

import vn.vku.gic.huy.letmecook.gui.Units;
import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.Resource;
import java.util.Optional;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;




public enum Item {

	BREAD(1),
	CHEESE(1),
	TOMATO(0), TOMATO_SAUCE(1),
	RAW_PATTY(0), GRILLED_PATTY(3), BURNT_PATTY(0),
	RAW_CHICKEN(0), GRILLED_CHICKEN(3), BURNT_CHICKEN(0),
	RAW_CHICKEN_NUGGETS(0), FRIED_CHICKEN_NUGGETS(4), BURNT_CHICKEN_NUGGETS(0),
	POTATO(0), RAW_FRIES(0), FRIES(4), BURNT_FRIES(0),
	DRINK(2),
	SALAD_HEAD(0), CHOPPED_SALAD(2),
	PIZZA_MARGHERITA(5), BURNT_PIZZA_MARGHERITA(0),
	;

	


	public static final Units SIZE = new Units(Workbench.SIZE.u() / 2);

	


	public final int price;

	


	private Image image = null;

	



	Item(final int price) {
		this.price = price;
	}

	





	public static Item fromString(String string) throws MalformedException {
		try {
			return Item.valueOf(string);
		} catch (IllegalArgumentException e) {
			throw new MalformedException("bad item");
		}
	}

	




	public static Optional<Item> optionalFromString(String string) {
		try {
			return Optional.of(Item.fromString(string));
		} catch (MalformedException e) {
			return Optional.empty();
		}
	}

	



	public Image getImage() {
		if (this.image == null) {
			this.image = new Image(Resource.get("item/" + this.toString().toLowerCase() + ".png"),
				SIZE.px(), SIZE.px(), true, false);
		}

		return this.image;
	}

	




	public void draw(GraphicsContext ctx, Coords coords) {
		ctx.drawImage(this.getImage(), coords.getX().px() - SIZE.px() / 2,
			coords.getY().px() - SIZE.px() / 2, SIZE.px(),
			SIZE.px());
	}

	



	@Override
	public final String toString() {
		return this.name();
	}
}
