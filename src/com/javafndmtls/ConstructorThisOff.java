package com.javafndmtls;

public class ConstructorThisOff extends B {
	ConstructorThisOff() {
		super(101);
		System.out.println("No arge cnts in Child");
	}

	public static void main(String[] args) {
		ConstructorThisOff constructorThisOff = new ConstructorThisOff();
	}

}

class B {
	B() {
		System.out.println("No arge cnts in B");
	}

	B(int a) {
		this();
		System.out.println("One arg cnts in B : "+a +23);
	}
}