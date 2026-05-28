package vn.vku.gic.huy.letmecook.orders;

import vn.vku.gic.huy.letmecook.gui.Units;
import vn.vku.gic.huy.letmecook.util.Coords;
import vn.vku.gic.huy.letmecook.util.MalformedException;
import vn.vku.gic.huy.letmecook.util.Vector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import javafx.scene.canvas.GraphicsContext;

public class Stack {

	



	private final List<Item> contents = Collections.synchronizedList(new ArrayList<>());

	


	public Stack() {
	}

	




	public static Stack of(Item... items) {
		Stack stack = new Stack();

		for (var item : items) {
			assert item != null;

			stack.contents.add(item);
		}

		return stack;
	}

	





	public static Stack fromString(String string) throws MalformedException {
		if (string == null) {
			throw new MalformedException("string is null");
		}

		Stack stack = new Stack();

		String[] itemStrings = string.split(",");

		for (String itemString : itemStrings) {
			stack.contents.add(Item.fromString(itemString));
		}

		return stack;
	}

	



	public synchronized void push(final Stack stack) {
		this.contents.addAll(stack.contents);
	}

	



	public boolean isEmpty() {
		return this.contents.isEmpty();
	}

	



	public Item reduceToSingleItem() {
		assert this.contents.size() == 1;

		return this.contents.get(0);
	}

	



	ArrayList<Item> toSorted() {
		var sorted = new ArrayList<>(this.contents);
		sorted.sort(Comparator.comparingInt(Enum::ordinal));

		return sorted;
	}

	



	public Item[] toArray() {
		return this.contents.toArray(new Item[0]);
	}

	



	public Stack copy() {
		Stack copy = new Stack();

		copy.push(this);

		return copy;
	}

	




	public boolean satisfies(Order order) {
		return this.equals(order.stack());
	}

	




	public void draw(GraphicsContext ctx, Coords coords) {
		for (var order : Order.values()) {
			if (this.satisfies(order)) {
				order.draw(ctx, coords);
				return;
			}
		}

		final Vector offset = new Vector(new Units(0), new Units(Item.SIZE.u() / -4));

		for (var item : this.toArray()) {
			item.draw(ctx, coords);

			coords.displace(offset);
		}
	}

	



	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		if (this.isEmpty()) {
			sb.append(",");
			return sb.toString();
		}

		for (Item item : this.contents) {
			sb.append(item);
			sb.append(",");
		}

		sb.deleteCharAt(sb.length() - 1);

		return sb.toString();
	}

	




	@Override
	public boolean equals(final Object object) {
		if (!(object instanceof Stack that) || this.contents.size() != that.contents.size()) {
			return false;
		}

		var thisSorted = this.toSorted();
		var thatSorted = that.toSorted();

		for (int i = 0; i < thisSorted.size(); ++i) {
			if (!thisSorted.get(i).equals(thatSorted.get(i))) {
				return false;
			}
		}

		return true;
	}

	



	@Override
	public int hashCode() {
		var itemOrdinals = this.toSorted().stream()
			.map(Enum::ordinal)
			.collect(Collectors.toList());

		return Objects.hash(itemOrdinals);
	}
}
