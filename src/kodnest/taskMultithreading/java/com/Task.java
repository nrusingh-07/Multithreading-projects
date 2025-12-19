package kodnest.taskMultithreading.java.com;

import java.util.*;

public class Task implements Runnable {
	public void run() {
		String name = Thread.currentThread().getName();
		if (name.equals("add")) {
			addition();
		} else if (name.equals("sub")) {
			substraction();
		} else {
			multiplication();
		}
	}

	void addition() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the 1st add item");
		int num1 = sc.nextInt();
		System.out.println("Enter the 2nd add item");
		int num2 = sc.nextInt();
		int addition = num1 + num2;
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Addition is: " + addition);
	}

	void substraction() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the 1st  sub item");
		int num1 = sc.nextInt();
		System.out.println("Enter the 2nd sub item");
		int num2 = sc.nextInt();
		int substraction = num1 - num2;
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Substaction is: " + substraction);
	}

	void multiplication() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the 1st  mul item");
		int num1 = sc.nextInt();
		System.out.println("Enter the 2nd  mul item");
		int num2 = sc.nextInt();
		int multiplication = num1 * num2;
		try {
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Multiplication is: " + multiplication);
	}
}
