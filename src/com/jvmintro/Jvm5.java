package com.jvmintro;

public class Jvm5 {
	static {
		System.out.println("Static block");
	}
	{
		System.out.println("Instance block");
	}

	public static void main(String[] args) {

		Jvm5 obj = new Jvm5();

		show();
		obj.print();

	}

	static void show() {
		System.out.println("static method");

	}

	void print() {
		System.out.println("print method");
		print1();
	}

	void print1() {
		System.out.println("print1 method");
		show();
	}

}
