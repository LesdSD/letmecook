package vn.vku.gic.huy.letmecook.cli;

import vn.vku.gic.huy.letmecook.server.Server;
import vn.vku.gic.huy.letmecook.util.Messenger;
import java.io.IOException;

public class ServerCLI {

	




	public static boolean consumeAction(String action) {
		switch (action) {
			case "clear" -> Console.clear();
			case "start" -> Server.the().start();
			case "stop" -> Server.the().stop();
			case "quit" -> {
				return false;
			}
		}

		return true;
	}

	


	public static void awaitAndConsumeActions() {
		
		ServerCLI.consumeAction("start");

		
		String action;
		try {
			do {
				action = Console.readln();
			} while (ServerCLI.consumeAction(action));
		} catch (IOException e) {
			Messenger.fatal(e,
				"An IO error occurred while reading from the console - quitting");
		}

		
		ServerCLI.consumeAction("stop");
	}
}
