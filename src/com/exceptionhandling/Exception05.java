package com.exceptionhandling;

public class Exception05 {

	public static void main(String[] args) {
		System.out.println("Main method started");

		try {
			System.out.println("in try");
			System.out.println(10 / 0);
		} catch (NullPointerException e) {
			System.out.println("In catch");
			System.out.println(10 / 0);
		} finally {
			System.out.println("finally");
		}
		System.out.println("main method ended");

//		int a = sum();
//		System.out.println(a);

	}

	static int sum() {
		try {

			return 2;
		} finally {
			System.out.println("Finally");
		}

	}

}
