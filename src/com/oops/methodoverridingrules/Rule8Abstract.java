package com.oops.methodoverridingrules;

public class Rule8Abstract {

	public static void main(String[] args) {

	}

}

abstract class A1 {
	abstract void sis();
}

class A2 extends A1 {

	@Override
	void sis() {

	}

	void sus() {
	}

}

abstract class A3 extends A2 {

	abstract void sus();
}
