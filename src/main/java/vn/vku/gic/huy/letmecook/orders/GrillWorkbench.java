package vn.vku.gic.huy.letmecook.orders;

import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.Identifier;
import vn.vku.gic.huy.letmecook.util.Resource;
import javafx.scene.image.Image;




public class GrillWorkbench extends TransformerWorkbench {

	




	public GrillWorkbench(Identifier identifier, Coords coords) {
		super(identifier, coords);
	}

	



	@Override
	public final Recipe[] getRecipes() {
		return new Recipe[]{
			new Recipe(Stack.of(Item.RAW_PATTY), 3, Stack.of(Item.GRILLED_PATTY), 10,
				Stack.of(Item.BURNT_PATTY)),
			new Recipe(Stack.of(Item.RAW_CHICKEN), 5, Stack.of(Item.GRILLED_CHICKEN), 10,
				Stack.of(Item.BURNT_CHICKEN)),
		};
	}

	


	@Override
	final void computeSurfaceImages() {
		this.surfaceImages.computeIfAbsent(null,
			key -> new Image(Resource.get("workbench/grill_active.png"), SIZE.px(), SIZE.px(), true,
				false));
		this.surfaceImages.computeIfAbsent(State.IDLE,
			key -> new Image(Resource.get("workbench/grill_idle.png"), SIZE.px(), SIZE.px(), true,
				false));
	}
}
