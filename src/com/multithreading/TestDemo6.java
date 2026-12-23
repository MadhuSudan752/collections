package com.multithreading;

class Thread1 extends Thread {
	int sum = 0;

	@Override
	public void run() {
		for (int i = 0; i <= 100; i++) {
			System.out.println("thread1 :" + i);
			sum += i;
		}
		System.out.println("The sum is t1 :" + sum);
	}
}

class Thread2 extends Thread {
	int sum = 0;

	@Override
	public void run() {
		for (int i = 0; i <= 100; i++) {
			System.out.println("thread2 :" + i);
			sum += i;
		}
		System.out.println("The sum is  t2 :" + sum);
	}

}

class Thread3 extends Thread {
	Thread2 t2;

	Thread3(Thread2 t2) {
		this.t2 = t2;
	}

	int sum = 0;

	@Override
	public void run() {
		for (int i = 0; i <= 100; i++) {
			System.out.println("thread3 :" + i);
			if (i == 50) {
				try {
					t2.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			sum = sum + i;
		}
		System.out.println("The sum is  t3 :" + sum);
	}

}

public class TestDemo6 {

	public static void main(String[] args) {

		Thread1 t1 = new Thread1();
		Thread2 t2 = new Thread2();
		Thread3 t3 = new Thread3(t2);

//		t1.start();
		t3.start();
		t2.start();

	}

}
