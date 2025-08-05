package multithreading;

public class Test {

	public static void main(String[] args) throws InterruptedException {
		
		MyThread t1 = new MyThread();
		System.out.println(t1.getState());
		t1.start();
		System.out.println(t1.getState());
		System.out.println(Thread.currentThread().getName());
		Thread.sleep(1000);
		System.out.println(t1.getState());
		t1.join();     // wait for this thread to die.
		System.out.println(t1.getState());
		
		
		MyRunnable t2 = new MyRunnable();
		Thread t3 = new Thread(t2);
		t3.start();
	}
}
