package com.vcubetasksatlab;

public class PrimeNumber {

	public static void main(String[] args) {
		sumOfDigits(55);
		
		System.out.println(1/10);

		
	}

	static void primNumbers(int number) {
		int count2 = 0;
		boolean flag = false;
		for (int i = 1; i <= number; i++) {
			int count = 0;
			for (int j = 1; j <= i; j++) {
				if (i % j == 0) {

					count++;
				}
			}
			if (count == 2) {
				flag = !flag;
				if (flag) {
					count2++;
					System.out.println(i);
				}
			}
		}
		System.out.println("Number of prime 1/2 numbers : " + count2);

	}

	static void sumOfDigits(long number) {
		
		long sum = 0;
		long rem = 0;

		while (number > 0) {
			rem = number % 10;
			sum = sum + rem;
			number = number / 10;

		}
		System.out.println("Sum of digits is : " + sum);
		
		if((sum/10)!=0) {
			sumOfDigits(sum);
			
		}
		


	}
}