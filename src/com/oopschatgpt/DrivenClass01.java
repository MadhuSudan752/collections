package com.oopschatgpt;

class A {
	int x = 10;

	A() {
		show();
	}

	void show() {
		System.out.println(x);
	}
}

class B extends A {
	int x = 20;

	B() {

	}

	void show() {
		System.out.println(x);
	}
}

public class DrivenClass01 {

	public static void main(String[] args) {

		B b = new B();

	}

}
