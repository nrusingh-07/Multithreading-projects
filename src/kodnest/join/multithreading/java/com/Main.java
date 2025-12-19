package kodnest.join.multithreading.java.com;

public class Main {
public static void main(String[] args) {
	System.out.println("Main thread started and open resources");
	Task t1 = new Task();
	Task t2 = new Task();
	Task t3 = new Task();
	
	t1.setName("Task 1");
	t2.setName("Task 2");
	t3.setName("Task 3");
	
	t1.start();
	t2.start();
	t3.start();
	System.out.println(t1.isAlive());
	System.out.println(t2.isAlive());
	System.out.println(t3.isAlive());
	try {
		t1.join();
		t2.join();
		t3.join();
		} catch(InterruptedException e) {
			e.printStackTrace();
		}
	System.out.println(t1.isAlive());
	System.out.println(t2.isAlive());
	System.out.println(t3.isAlive());
	
	System.out.println("Main thread completed and close resources");
}
}
