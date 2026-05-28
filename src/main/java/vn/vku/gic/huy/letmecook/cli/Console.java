package vn.vku.gic.huy.letmecook.cli;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.NoSuchElementException;
import java.util.Scanner;




public class Console {

	


	private static final boolean DEBUG_DEACTIVATE = false;

	


	private static final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

	
	static {
		
		System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true,
			StandardCharsets.UTF_8));

		Console.clear();
	}

	




	public static String readln() throws IOException {
		
		System.out.print("\033[H\033[K\033[2B\033[K\033[A > \033[K");

		String input;
		try {
			input = scanner.nextLine();
		} catch (NoSuchElementException | IllegalStateException e) {
			input = null;
		}

		
		System.out.print("\0338");

		if (input == null) {
			throw new IOException();
		}
		return input;
	}

	



	public static synchronized void println(String string) {
		if (!DEBUG_DEACTIVATE) {
			System.out.print("\0338" + string + "\n\0337\033[2;4H");
		}
	}

	


	public static synchronized void clear() {
		if (!DEBUG_DEACTIVATE) {
			System.out.print("\033[2J\033[4H\0337");
		}
	}
}
