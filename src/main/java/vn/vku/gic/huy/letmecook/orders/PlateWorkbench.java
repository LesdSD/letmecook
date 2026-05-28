package vn.vku.gic.huy.letmecook.orders;

import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.Identifier;




public class PlateWorkbench extends Workbench {

	


	private Stack contents = new Stack();

	




	public PlateWorkbench(Identifier identifier, Coords coords) {
		super(identifier, coords);
	}

	



	@Override
	public Stack peekContents() {
		return this.contents;
	}

	



	@Override
	public void forceSetContentsAccordingToState(Stack contents) {
		this.contents = contents;
	}

	




	@Override
	public Stack trade(Stack offer) {
		if (offer.isEmpty()) {
			Stack content = this.peekContents();
			this.contents = new Stack();
			return content;
		}

		contents.push(offer);
		return new Stack();
	}

	


	@Override
	final void computeSurfaceImages() {
	}
}
