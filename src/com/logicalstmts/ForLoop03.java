package com.logicalstmts;

import java.util.Scanner;

public class ForLoop03 {

	public static void main(String[] args) {

//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a number");
//		int n = sc.nextInt();

		System.out.println(recursiveFact(5));

	}

	static void fiboncci() {

	}

	static boolean perfectNumber(int number) {
		boolean flag = false; // recomended but not used here
		if (number == 1)
			return true;
		int sum = 0;
		for (int i = 1; i <= number / 2; i++) {
			if (number % i == 0) {
				sum = sum + i;
				System.out.println(i);
			}
		}
		if (sum == number)
			return true;
		return false;
	}

	static void sumOfNumbers(int number) {
		int sum = 0;

		for (int i = 0; i <= number; i++) {
			sum = sum + i;
		}
		System.out.println("Sum of digits is : " + sum);

	}

	static void sumOfDigits(int number) {
		int sum = 0;
		int rem = 0;

//		while (number > 0) {
//			rem = number % 10;
//			number = number / 10;
//			sum = sum + rem;
//		}

		for (; number > 0; number /= 10) {
			rem = number % 10;
			sum = sum + rem;

		}
		System.out.println("Sum of digits is : " + sum);

	}

	static void primNumbers(int number) {
		int count2 = 0;

		for (int i = 1; i <= number; i++) {
			int count = 0;
			for (int j = 1; j <= i; j++) {
				if (i % j == 0) {
					count++;
				}
			}
			if (count == 2) {
				count2++;
				System.out.println(i);
			}
		}
		System.out.println(count2);

	}

	static int fact(int number) {
		int fact = 1;
		for (int i = 1; i <= number; i++) {
			fact *= i;
		}

		return fact;
	}

	static int recursiveFact(int number) {
		if (number == 1 || number == 0)
			return 1;

		return number * recursiveFact(number - 1);

	}
}
