package vn.vku.gic.huy.letmecook.orders;

import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.Identifier;





public class ItemWorkbench extends Workbench {

	


	private final Item content;

	





	public ItemWorkbench(Identifier identifier, Coords coords, Item content) {
		super(identifier, coords);

		this.content = content;
	}

	



	@Override
	public Stack peekContents() {
		return Stack.of(this.content);
	}

	



	@Override
	public void forceSetContentsAccordingToState(Stack contents) {
		assert contents.equals(Stack.of(this.content));
	}

	




	@Override
	public Stack trade(Stack offer) {
		if (!offer.isEmpty()) {
			return offer;
		}

		return this.peekContents();
	}

	


	@Override
	final void computeSurfaceImages() {
	}
}
