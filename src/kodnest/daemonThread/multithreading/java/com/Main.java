package kodnest.daemonThread.multithreading.java.com;

public class Main {
public static void main(String[] args) {
	MsWorldd ms1 = new MsWorldd();
	MsWorldd ms2 = new MsWorldd();
	MsWorldd ms3 = new MsWorldd();
	ms1.setName("type");
	ms2.setName("spellcheck");
	ms3.setName("saving");
	
	ms2.setPriority(Thread.MIN_PRIORITY);
	ms3.setPriority(Thread.MIN_PRIORITY);
	
	ms2.setDaemon(true);
	ms3.setDaemon(true);
	
	ms1.start();
	ms2.start();
	ms3.start();
}
}
