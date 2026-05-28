package vn.vku.gic.huy.letmecook.util;




public class SanitizedName {

	


	public static final int MAX_LENGTH = 20;

	


	private final String content;

	



	private SanitizedName(String content) {
		this.content = content;
	}

	




	public static boolean canContain(int c) {
		return
			c == '_' ||
				(c >= 'a' && c <= 'z') ||
				(c >= 'A' && c <= 'Z') ||
				(c >= '0' && c <= '9');
	}

	





	public static SanitizedName createOrThrow(String string) throws MalformedException {
		if (string == null) {
			throw new MalformedException("string is null");
		}

		StringBuilder sb = new StringBuilder();

		for (var c : string.toCharArray()) {
			if (SanitizedName.canContain(c)) {
				sb.append(c);
			}
		}

		if (sb.isEmpty()) {
			throw new MalformedException("name is empty");
		}

		return new SanitizedName(sb.substring(0, Math.min(sb.length(), MAX_LENGTH)));
	}

	





	public static SanitizedName createOrUseFallback(String string, SanitizedName fallback) {
		try {
			return SanitizedName.createOrThrow(string);
		} catch (MalformedException e) {
			return fallback;
		}
	}

	




	public static SanitizedName createUnsafe(String string) {
		try {
			return SanitizedName.createOrThrow(string);
		} catch (MalformedException e) {
			assert false : "unsafe sanitization failed";

			return null;
		}
	}

	




	public static boolean qualifies(String string) {
		try {
			SanitizedName.createOrThrow(string);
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
