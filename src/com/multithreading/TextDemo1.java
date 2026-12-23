package com.multithreading;

public class TextDemo1 extends Thread  {

	public static void main(String[] args) {

		System.out.println("Main method started");
		TextDemo1 t1 = new TextDemo1();
		System.out.println(Thread.currentThread());
		t1.start();
//		t1.start();//IllegalThreadStateException

		for (int i = 0; i < 10; i++) {
			System.out.println("Main : " + i);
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
