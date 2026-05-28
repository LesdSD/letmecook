package vn.vku.gic.huy.letmecook.util;

import java.util.concurrent.atomic.AtomicInteger;




public class IdentifierFactory {

	


	private final AtomicInteger previous = new AtomicInteger(Identifier.NONE.identifier);

	



	public Identifier next() {
		return new Identifier(this.previous.incrementAndGet());
	}
}
