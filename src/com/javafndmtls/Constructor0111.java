package com.javafndmtls;

public class Constructor0111 {
	int id;
	String name;

	Constructor0111(int id1, String name1) {

		id = id1;
		name = name1;

	}

	Constructor0111() {

		System.out.println("parameterless contructor!!!");

	}

	Constructor0111(String name) {
		System.out.println("parameterized contructor");
		System.out.println("My name is : " + name);
	}

	Constructor0111(int a, int b) {

		System.out.println("overloaded method");
		int sum = a + b;
//		System.out.println("The sum is :" + sum);

	}

	public static void main(String[] args) {
		System.out.println("main method started");

		Constructor0111 c1 = new Constructor0111();
		Constructor0111 c2 = new Constructor0111("Madhusudan");
		Constructor0111 c3 = new Constructor0111(1, 2);
		Constructor0111 c4 = new Constructor0111(101, "madhusudan");
		System.out.println(c4.id);
		System.out.println(c4.name);
		
		c4.show();

	}
	
	void show() {
		System.out.println(id);
		System.out.println(name);
	}

	/*
	 * 1)without constructor no object creation or initilazation
	 * 
	 * 2) constructor cannot return even void also
	 *
	 * 3) if we return anything compiler will not throw any error ,that compiler
	 * consider as a normal method not constructor
	 * 
	 * 4)constructor must be the class name
	 * 
	 * 5)without constructors there is no java
	 * 
	 * 6)every class in java will use constructors without constructor there is
	 * object
	 * 
	 * 7)even object class have constructor
	 * 
	 * 8) if java class does not contain any constructor then java compiler create a
	 * default constructor
	 * 
	 * 
	 * 9) Types of constructors:
	 * 
	 * >default >no-arg >parameterized other topic constructors >constructor
	 * chaining >constructor copying
	 * 
	 */
}
