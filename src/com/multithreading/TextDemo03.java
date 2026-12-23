package com.multithreading;

public class TextDemo03 extends Thread {

	public static void main(String[] args) {

//		TextDemo03 t3 = new TextDemo03();
		Thread t = new Thread();
		t.start();
		C c = new C();
		c.print();

	}

	public void run() {
		System.out.println("run method called");

	}
//	@Override
//	public void start() {
//		System.out.println("Start method called");
//	}

}

class A extends C {

	@Override
	public void print() {
		System.out.println("A class print");
	}

}

class C implements B {
	public void show() {

	};

	public void print() {
		System.out.println("C class print");
	}
}

interface B {
	public void show();
}
