package com.operators;

class A {
//	static {
//		System.out.println("Parent static block");
//	}
//	{
//		System.out.println("Parent instance block");
//	}
//
//	A() {
//		System.out.println("parent constructor");
//	}
}

public class Swapping extends A {

	public static void main(String[] args) {
		// Swapping the numbers
		// 1 without temp

		int a = 10;
		int b = 20;

//		a=a+b;//a=30
//		b=a-b;//b=10
//		a=a-b;//a=20
//		System.out.println(a);
//		System.out.println(b);

		// bitwise operator

		a = a ^ b;// a=30
		b = a ^ b;// b=10
		a = a ^ b;// a=20
		System.out.println(a);
		System.out.println(b);

		Swapping swapping = new Swapping();

		// Incompatible conditional operand types Swapping and Operators04

//		System.out.println(swapping instanceof Operators04);

		System.out.println(null instanceof Number);// false
		
		System.out.println(swapping instanceof A);//true
		
		A a1 = new A();
		System.out.println(a1 instanceof Swapping);//false

	}

//	Swapping() {
//		System.out.println("child contructor");
//	}
//
//	{
//		System.out.println("child intance");
//	}
//	static {
//		System.out.println("child static block");
//	}

}
