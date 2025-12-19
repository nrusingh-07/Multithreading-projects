package kodnest.synchronisation.multithreading.java.com;

public class Printer implements Runnable{


	synchronized  public void run() {
		try {
	
		String name  = Thread.currentThread().getName();
		System.out.println(name + " Started using printer");
		Thread.sleep(3000);
		System.out.println(name + " using printer");
		Thread.sleep(3000);
		System.out.println(name + " stopped using printer");
		Thread.sleep(3000);
	} catch (Exception e) {
		e.printStackTrace();
	}
	

}
}