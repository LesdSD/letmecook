package vn.vku.gic.huy.letmecook.util;




public class FatalExceptionHandler implements Thread.UncaughtExceptionHandler {
	




	@Override
	public void uncaughtException(Thread t, Throwable e) {
		Messenger.fatal("Unhandled exception in " + t.getName() + ": " + e.getMessage());
		System.exit(1);
	}
}
