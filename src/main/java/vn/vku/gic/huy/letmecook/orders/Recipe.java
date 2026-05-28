package vn.vku.gic.huy.letmecook.orders;




public record Recipe(Stack items, int preparationTimeSeconds, Stack result,
                     int expirationTimeSeconds, Stack ruined) {

	





	public Recipe(Stack items, int preparationTimeSeconds, Stack result) {
		this(items, preparationTimeSeconds, result, 0, null);
	}

	




	public Stack items() {
		return this.items.copy();
	}

	



	public Stack result() {
		return this.result.copy();
	}

	



	public Stack ruined() {
		return this.ruined.copy();
	}
}
