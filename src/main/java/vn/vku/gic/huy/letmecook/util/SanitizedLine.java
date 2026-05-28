package vn.vku.gic.huy.letmecook.util;




public class SanitizedLine {

	


	private final String content;

	



	private SanitizedLine(String content) {
		this.content = content;
	}

	




	public static boolean canContain(int c) {
		return c != '\r' && c != '\n';
	}

	





	public static SanitizedLine createOrThrow(String string) throws MalformedException {
		if (string == null) {
			throw new MalformedException("string is null");
		}

		if (string.isBlank()) {
			throw new MalformedException("string is blank");
		}

		if (string.chars().anyMatch(c -> !SanitizedLine.canContain(c))) {
			throw new MalformedException("string contains illegal character(s)");
		}

		return new SanitizedLine(string);
	}

	




	public static boolean qualifies(String string) {
		try {
			SanitizedLine.createOrThrow(string);
		} catch (MalformedException e) {
			return false;
		}

		return true;
	}

	



	@Override
	public String toString() {
		return this.content;
	}
}
