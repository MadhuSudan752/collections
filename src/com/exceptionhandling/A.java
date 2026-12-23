package com.exceptionhandling;

public class A {
	static int sum() {
		int x = 10;
		try {
			return x;
		} finally {
			x = 69;
		}
	}

	public static void main(String[] args) {
		System.out.println(sum());
	}

}
