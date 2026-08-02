package com.logicalstmts;

public class Class02 {

	public static void main(String[] args) {
		// nested if else

		int a = 20, b = 3, c = 23;

		if (a > b) {
			if (a > c) {
				System.out.println("a is big");
			} else {
				System.out.println(" c is bigg");
			}
		} else if (b > c) {
			System.out.println("b is big");
		} else {
			System.out.println("c is big");
		}
	}

}
