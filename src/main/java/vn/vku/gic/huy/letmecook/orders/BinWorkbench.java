package vn.vku.gic.huy.letmecook.orders;

import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.Identifier;




public class BinWorkbench extends Workbench {

	




	public BinWorkbench(Identifier identifier, Coords coords) {
		super(identifier, coords);
	}

	



	@Override
	public Stack peekContents() {
		return new Stack();
	}

	



	@Override
	public void forceSetContentsAccordingToState(Stack contents) {
		assert contents.isEmpty();
	}

	




	@Override
	public Stack trade(Stack offer) {
		return this.peekContents();
	}

	


	@Override
	final void computeSurfaceImages() {
	}
}
