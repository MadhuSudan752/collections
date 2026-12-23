package com.multithreading;

import java.util.Iterator;

public class TestDemo4 extends Thread {

	public static void main(String[] args) {
		Thread.currentThread().setPriority(MAX_PRIORITY);

		System.out.println("main method started");
		TestDemo4 t4 = new TestDemo4();
//		System.out.println(Thread.currentThread().getPriority());
		t4.setDaemon(true);
		t4.start(); 
//		t4.setName("madhu");

//		for (int i = 0; i <= 10; i++) {
//			System.out.println("main" + i);
//		}

		System.out.println("main method ended");

	}
 
	@Override
	public void run() {
		System.out.println("Run method started");

//		Thread.currentThread().setPriority(MAX_PRIORITY);
		System.out.println(Thread.currentThread().getPriority());
//		System.out.println(Thread.currentThread().getName());
//		for (int i = 0; i <= 10; i++) {
//			System.out.println("run" + i);
//		}
		System.out.println("Run method ended");
	}

}
