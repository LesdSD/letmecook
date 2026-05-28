package vn.vku.gic.huy.letmecook.util;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.BooleanSupplier;




public class Schedule {

	


	private final ScheduledFuture<?> future;

	



	private Schedule(ScheduledFuture<?> future) {
		this.future = future;
	}

	




	private static ScheduledExecutorService newScheduledExecutorService(String name) {
		return Executors.newScheduledThreadPool(1, runnable -> {
			Thread thread = new Thread(runnable, name);
			thread.setDaemon(true);
			return thread;
		});
	}

	






	public static Schedule atFixedRate(Callable<?> callable, long period, String name) {
		return new Schedule(Schedule.newScheduledExecutorService(name)
			.scheduleAtFixedRate(() -> callAndHandleExceptions(callable), 0, period,
				TimeUnit.MILLISECONDS));
	}

	





	public static Schedule withFixedDelay(Callable<Object> callable, long period,
		String name) {
		return new Schedule(Schedule.newScheduledExecutorService(name)
			.scheduleWithFixedDelay(() -> callAndHandleExceptions(callable), 0, period,
				TimeUnit.MILLISECONDS));
	}

	



	public static void waitWhile(BooleanSupplier predicate,
		Callable<Object> consequence, long period, String name) {
		var thread = new Thread(() -> {
			try {
				while (predicate.getAsBoolean()) {
					Thread.sleep(period);
				}
			} catch (InterruptedException e) {
				throw new RuntimeException(e);
			}
			callAndHandleExceptions(consequence);
		}, name);
		thread.setDaemon(true);
		thread.start();
	}

	



	private static void callAndHandleExceptions(Callable<?> callable) {
		try {
			callable.call();
		} catch (Throwable t) {
			if (!(t instanceof CompletedException)) {
				Thread.getDefaultUncaughtExceptionHandler()
					.uncaughtException(Thread.currentThread(), t);
			}
		}
	}

	


	public void stop() {
		assert !this.future.isDone() : "future already cancelled";

		this.future.cancel(true);
	}
}
