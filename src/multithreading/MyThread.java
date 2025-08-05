package multithreading;

public class MyThread extends Thread {

	@Override
	public void run() {
		super.run();
		System.out.println("Thread running...");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	
}
