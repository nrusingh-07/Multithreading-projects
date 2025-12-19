package kodnest.multithreading.java.com;

import java.util.Scanner;

public class Activity extends Thread {

	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		if (name.equals("bank")) {
			banking();
		} else if (name.equals("add")) {
			addition();
		} else {
			printing();
		}
	}

	void banking() {
		System.out.println("Bank actively started");
		Scanner sc = new Scanner(System.in);
		int pwd = 1234;
		System.out.println("Enter the password");
		int upwd = sc.nextInt();
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (pwd == upwd) {
			System.out.println("Access your account");
		} else {
			System.out.println("Wrong password");
		}
	}

	void addition() {
		System.out.println("Additions actively started");
		int a = 10;
		int b = 20;
		int res = a + b;
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println(res);
		System.out.println("Addition activity  completed");
	}

	void printing() {
		for (int i = 1; i <= 10; i++) {
			try {
				Thread.sleep(3000);
			} catch (Exception e) {
				e.printStackTrace();
			}
			System.out.println("Kodnest");
		}
		System.out.println("Printing activity completed");
	}

}
