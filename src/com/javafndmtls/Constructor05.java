package com.javafndmtls;

public class Constructor05 extends A {
	int age;
	String city;

	Constructor05(int id, String name, int age, String city) {
		super(id, name);
	}

	Constructor05() {

		System.out.println("no arge contructor is calle from 5");

	}

	public static void main(String[] args) {

		Constructor05 c5 = new Constructor05();

		Constructor05 c6 = new Constructor05(101, "madhusudan", 23, "hyd");
		System.out.println(c6.id);

	}

}

class A {
	int id;
	String name;

	A() {
		System.out.println("no arg contructor is called from A class");
	}

	A(int id, String name) {
		this.id = id;
		this.name = name;
	}
}
