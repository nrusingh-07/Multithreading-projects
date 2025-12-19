package kodnest.taskMultithreading.java.com;

public class Main {
public static void main(String[] args) {
	Task t = new Task();
	
	Thread t1 = new Thread(t);
	Thread t2 = new Thread(t);
	Thread t3 = new Thread(t);
	
	
	t1.setName("add");
	t2.setName("sub");
	t3.setName("mul");
	
	t1.start();
	t2.start();
	t3.start();

}
}
