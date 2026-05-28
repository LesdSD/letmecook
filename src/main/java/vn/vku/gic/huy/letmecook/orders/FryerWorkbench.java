package vn.vku.gic.huy.letmecook.orders;

import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.Identifier;
import vn.vku.gic.huy.letmecook.util.Resource;
import javafx.scene.image.Image;




public class FryerWorkbench extends TransformerWorkbench {

	




	public FryerWorkbench(Identifier identifier, Coords coords) {
		super(identifier, coords);
	}

	



	@Override
	public final Recipe[] getRecipes() {
		return new Recipe[]{
			new Recipe(Stack.of(Item.RAW_FRIES), 3, Stack.of(Item.FRIES), 10,
				Stack.of(Item.BURNT_FRIES)),
			new Recipe(Stack.of(Item.RAW_CHICKEN_NUGGETS), 5, Stack.of(Item.FRIED_CHICKEN_NUGGETS),
				10,
				Stack.of(Item.BURNT_CHICKEN_NUGGETS)),
		};
	}

	


	@Override
	final void computeSurfaceImages() {
		this.surfaceImages.computeIfAbsent(null,
			key -> new Image(Resource.get("workbench/fryer_active.png"), SIZE.px(), SIZE.px(), true,
				false));
		this.surfaceImages.computeIfAbsent(State.IDLE,
			key -> new Image(Resource.get("workbench/fryer_idle.png"), SIZE.px(), SIZE.px(), true,
				false));
	}
}
