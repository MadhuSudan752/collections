package com.oops.inheritance;

class Parent {
	int x = 20;

	Parent() {
		System.out.println(x);
		show();

	}

	void show() {
		System.out.println("Parent");
	}

}

class Child extends Parent {
	int x = 30;

	Child() {

		System.out.println(x);
	}

	void show() {
		System.out.println("child");
	}
}

public class A {

	public static void main(String[] args) {

//		A1 a1 = new A2();
//		a1.print();
//	

		Child child = new Child();

	}

}

class A1 {
	static void print() {
		System.out.println("parent");
	}
}

class A2 extends A1 {
	static void print() {
		System.out.println("Child");
	}
}
