package com.oops.polymorphism;

public class MethodOverLoa04rulesAndVarargs {

	public static void main(String[] args) {
		MethodOverLoa04rulesAndVarargs m = new MethodOverLoa04rulesAndVarargs();

		m.add(12, 23, 45, 67, 8);
		m.add(12, 23, 7, 8);
		m.add(12, 8);
		m.add(12, 8);

	}

	void add(int... a) {// varargs
		int sum = 0;
		for (int i : a) {
			sum += i;

		}
		System.out.println(sum);
		System.out.println();
	}

}
