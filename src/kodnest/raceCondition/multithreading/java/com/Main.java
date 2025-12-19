package kodnest.raceCondition.multithreading.java.com;

public class Main {
public static void main(String[] args) {
	MsWorld ms1 = new MsWorld();
	MsWorld ms2 = new MsWorld();
	MsWorld ms3 = new MsWorld();
	
	
	ms1.setName("type");
	ms2.setName("spellcheck");
	ms3.setName("saving");
	
	ms1.start();
	ms2.start();
	ms3.start();
}
}
