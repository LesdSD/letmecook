package vn.vku.gic.huy.letmecook.util;

import vn.vku.gic.huy.letmecook.cli.Console;
import vn.vku.gic.huy.letmecook.gui.ClientGUI;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;




public class Messenger {

	


	private static Logger LOGGER;

	



	public static Logger getLogger() {
		assert Messenger.LOGGER != null : "no logger selected";

		return Messenger.LOGGER;
	}

	



	public static void selectLogger(String name) {
		assert name != null : "no logger name provided";

		Messenger.LOGGER = LogManager.getLogger(name);
	}

	




	public static void chat(String author, String message) {
		Console.println("\033[97m[chat] " + author + ": " + message + "\033[0m");
		Messenger.getLogger().info("{}: {}", author, message);
		if (ClientGUI.exists()) {
			ClientGUI.the().addMessage("chat", author, null, message);
		}
	}

	





	public static void chat(String author, String recipient, String message) {
		Console.println(
			"\033[90m[whisper] (to " + recipient + ") " + author + ": " + message + "\033[0m");
		Messenger.getLogger().info("(to {}) {}: {}", recipient, author, message);
		if (ClientGUI.exists()) {
			ClientGUI.the().addMessage("whisper", author, recipient, message);
		}
	}

	




	public static void yell(String author, String message) {
		Console.println("\033[92m[yell] " + author + ": " + message + "\033[0m");
		Messenger.getLogger().info("(yelled) {}: {}", author, message);
		if (ClientGUI.exists()) {
			ClientGUI.the().addMessage("yell", author, null, message);
		}
	}

	



	public static void info(String message) {
		Console.println("\033[94m[info] " + message + "\033[0m");
		Messenger.getLogger().info(message);
	}

	




	public static void warn(Exception e, String message) {
		warn(message);
	}

	



	public static void warn(String message) {
		Console.println("\033[93m[warn] " + message + "\033[0m");
		Messenger.getLogger().warn(message);
	}

	




	public static void error(Exception e, String message) {
		error(message);
	}

	



	public static void error(String message) {
		Console.println("\033[91m[error] " + message + "\033[0m");
		Messenger.getLogger().error(message);
	}

	




	public static void fatal(Exception e, String message) {
		fatal(message);
	}

	



	public static void fatal(String message) {
		Console.println("\033[31m[fatal] " + message + "\033[0m");
		Messenger.getLogger().fatal(message);
	}

	



	public static void user(String message) {
		Console.println("\033[96m[user] " + message + "\033[0m");
		Messenger.getLogger().info("* {}", message);
		if (ClientGUI.exists()) {
			ClientGUI.the().addMessage("user", null, null, message);
		}
	}
}
