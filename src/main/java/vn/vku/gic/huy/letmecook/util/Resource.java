package vn.vku.gic.huy.letmecook.util;

import vn.vku.gic.huy.letmecook.Main;
import java.net.URL;




public class Resource {

	




	public static String get(String path) {
		URL url = Main.class.getResource("/" + path);

		assert url != null : "Missing resource: \"" + path + "\"";

		return url.toExternalForm();
	}
}
