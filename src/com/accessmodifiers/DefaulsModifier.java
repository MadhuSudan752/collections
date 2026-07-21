package com.accessmodifiers;

public class DefaulsModifier {
	int number;

	void sum() {
		System.out.println("default block sum");
	}

	public void sum111() {
		System.out.println("default block sum");
	}

	private int sum222(int a) {
		System.out.println("priavte method");
		return 10;
	}

	protected void sum33() {
		System.out.println("protected block");
	}
}
