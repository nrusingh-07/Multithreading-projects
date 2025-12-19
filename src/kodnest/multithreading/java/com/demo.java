package kodnest.multithreading.java.com;

public class demo {
public static void main(String[] args) {
	Thread t = Thread.currentThread();
	System.out.println(t);
	t.setName("Ram");
	t.setPriority(4);
	System.out.println(t);
}
}
