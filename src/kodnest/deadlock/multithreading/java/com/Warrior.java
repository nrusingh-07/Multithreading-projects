package kodnest.deadlock.multithreading.java.com;

public class Warrior implements Runnable {
	String resource1 = "sarpastra";
	String resource2 = "Garudastra";
	String resource3 = "Pashupastra";

	@Override
	public void run() {
       String name = Thread.currentThread().getName();
       if(name.equals("karna")){
    	   karnaAcquireResource();
       }  
       else {
    	   arjunAcquireResource();
       }
	}

	public void karnaAcquireResource() {
		try {
			Thread.sleep(5000);
			synchronized (resource1) {
                 System.out.println(Thread.currentThread().getName() + " has acquired" + resource1);
                 Thread.sleep(5000);
                 synchronized (resource2) {
                	  System.out.println(Thread.currentThread().getName() + " has acquired" + resource2);
                	  Thread.sleep(5000);
                	  synchronized (resource3) {
                		  System.out.println(Thread.currentThread().getName() + " has acquired" + resource3);
                		  Thread.sleep(5000);
                	  }
                 }
			}
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}
	
	public void arjunAcquireResource() {
		try {
			Thread.sleep(5000);
			synchronized (resource1) {
                 System.out.println(Thread.currentThread().getName() + " has acquired" + resource1);
                 Thread.sleep(5000);
                 synchronized (resource2) {
                	  System.out.println(Thread.currentThread().getName() + " has acquired" + resource2);
                	  Thread.sleep(5000);
                	  synchronized (resource3) {
                		  System.out.println(Thread.currentThread().getName() + " has acquired" + resource3);
                		  Thread.sleep(5000);
                	  }
                 }
			}
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}
}
