package com.oops.polymorphism;

public class MethodOverLoa02 extends MethodOverLoa01 {

	void show() {
		System.out.println("Child Show method called");
	}

	void print() {
		System.out.println("Child print no arg method called");
	}

	void print(int a) {
		System.out.println("Child print one arg method called");
	}

	void print(int a, int b) {
		System.out.println("Child print two arg method called");
	}

	public static void main(String[] args) {
		MethodOverLoa02 md2 = new MethodOverLoa02();

		System.out.println("string");// String

		System.out.println(md2);// Object

		md2.print();
		md2.print(12);
		md2.print(12, 23);

		long l = 0x372f7a8d;
		System.out.println(l);
		System.out.println(md2.hashCode());

//		byte b=23;
//		
//		System.out.println(b);
//		demo(b);

		md2.test(12, 23, 45, 67, 8);
		md2.test(12, 23, 7, 8);
		md2.test(12, 8);
		md2.test(12, 8);

		demo(12);

	}

	static void demo(float b) {
		System.out.println("Float");
		System.out.println(b);
	}

	static void demo(int b) {
		System.out.println("int");
		System.out.println(b);
	}

	static void demo(long b) {
		System.out.println("int");
		System.out.println(b);
	}

	void test(int... a) {// varargs method
		for (int i : a) {
			System.out.println(i);
		}
		System.out.println();
	}

}
