package kodnest.daemonThread.multithreading.java.com;

public class MsWorldd extends Thread{
	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		if(name.equals("type")) {
			typing();
		} else if(name.equals("spellcheck")) {
			spellchecking();
		} else {
			saving();
		}
	}
public void typing() {
	for(int i = 1; i <= 5; i++) {
		System.out.println("Typing");
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
public void spellchecking() {
	for(; ; ) {
		System.out.println("Spelling is getting checked");
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
public void saving() {
	for(; ;) {
		System.out.println("Auto saving");
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
}
