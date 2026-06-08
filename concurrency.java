public class concurrency {
	public static void main(String[] args) {
		Thread countUpThread = new Thread(new CountUpTask(), "CountUpThread");
		Thread countDownThread = new Thread(new CountDownTask(), "CountDownThread");

		countUpThread.start();

		try {
			// Ensure countdown starts only after count-up reaches 20.
			countUpThread.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			System.err.println("Main thread interrupted while waiting for count-up to finish.");
			return;
		}

		countDownThread.start();

		try {
			countDownThread.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			System.err.println("Main thread interrupted while waiting for count-down to finish.");
		}
	}

	private static class CountUpTask implements Runnable {
		@Override
		public void run() {
			for (int i = 0; i <= 20; i++) {
				System.out.println(Thread.currentThread().getName() + " -> " + i);
			}
		}
	}

	private static class CountDownTask implements Runnable {
		@Override
		public void run() {
			for (int i = 20; i >= 0; i--) {
				System.out.println(Thread.currentThread().getName() + " -> " + i);
			}
		}
	}
}
