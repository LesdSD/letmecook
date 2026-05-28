package vn.vku.gic.huy.letmecook.orders;

import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.Identifier;
import javafx.scene.canvas.GraphicsContext;




public class ChoppingWorkbench extends TransformerWorkbench {

	




	public ChoppingWorkbench(Identifier identifier, Coords coords) {
		super(identifier, coords);
	}

	



	@Override
	public final Recipe[] getRecipes() {
		return new Recipe[]{
			new Recipe(Stack.of(Item.TOMATO), 0, Stack.of(Item.TOMATO_SAUCE)),
			new Recipe(Stack.of(Item.SALAD_HEAD), 0, Stack.of(Item.CHOPPED_SALAD)),
			new Recipe(Stack.of(Item.POTATO), 0, Stack.of(Item.RAW_FRIES)),
			new Recipe(Stack.of(Item.RAW_CHICKEN), 0, Stack.of(Item.RAW_CHICKEN_NUGGETS)),
		};
	}

	


	@Override
	final void computeSurfaceImages() {
	}

	@Override
	final void drawProgress(GraphicsContext ctx) {
	}
}
