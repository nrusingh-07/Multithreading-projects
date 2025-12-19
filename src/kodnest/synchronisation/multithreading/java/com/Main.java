package kodnest.synchronisation.multithreading.java.com;

public class Main {
public static void main(String[] args) {
	Printer p = new Printer();
	Thread t1 = new Thread(p);
	Thread t2 = new Thread(p);
	Thread t3 = new Thread(p);
	
	t1.setName("python dev");
	t2.setName("java dev");
	t3.setName("c dev");
	
	t1.start();
	t2.start();
	t3.start();
}
}
