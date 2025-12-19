package kodnest.join.multithreading.java.com;

public class Task extends Thread {

	@Override
	public void run() {
		String name = Thread.currentThread().getName();

		if (name.equals("Task 1")) {
			task1();
		} else if (name.equals("Task 2")) {
			task2();
		} else {
			task3();
		}
	}

	void task1() {
		System.out.println("Task 1 started");
		for (int i = 1; i <= 5; i++) {
			System.out.println("Task 1 is using resources");

			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

			System.out.println("Task 1 completed");
		}
	}

	void task2() {
		System.out.println("Task 2 started");
		for (int i = 1; i <= 5; i++) {
			System.out.println("Task 2 is using resources");
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Task 2 completed");
		}
	}

	void task3() {
		System.out.println("Task 3 started");
		for (int i = 1; i <= 5; i++) {
			System.out.println("Task 3 is using resources");
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Task 3 completed");
		}
	}

}
