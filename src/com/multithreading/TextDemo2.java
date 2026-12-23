package com.multithreading;

public class TextDemo2 implements Runnable {

	public static void main(String[] args) {

		System.out.println("Main method started");
		TextDemo2 td1 = new TextDemo2();
		System.out.println(Thread.currentThread());

		Thread t1 = new Thread(td1);
		t1.run();//no calls run method//here override the tread run method

		for (int i = 0; i < 10; i++) {
			System.out.println("main : " + i);
		}
		System.out.println("Main method ended");

	}

	public void run() {
		System.out.println("run method started");
		System.out.println(Thread.currentThread());

		for (int i = 0; i < 10; i++) {
			System.out.println("run : " + i);
		}
		System.out.println("Run method ended");

	}

}
