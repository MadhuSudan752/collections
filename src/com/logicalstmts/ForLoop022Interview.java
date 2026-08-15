package com.logicalstmts;

public class ForLoop022Interview {

	public static void main(String[] args) {

		findFactors(24);
		perfect(28);

	}

	static void findFactors(int number) {
		// find factors of a number
		int a = number;
		int count = 0;// count for prime
		for (int i = 1; i <= a / 2; i++) {// /2 is for reduce the loop
			// because of any number 1/2 is highest factor
			if (a % i == 0) {// find factors of a number
				count++;
				System.out.println(i);
			}
//					System.out.println(count);
		}
		if (count == 2) {
			System.out.println("prime number");
			System.out.println("The count is : " + count);
		}

	}

	static void perfect(int number) {
		// Perfect number
		int sum = 0;

				for(int i=1;i<number;i++) {
					
					if(number%i==0) {
					 sum=sum+i;
					}
						
				}
		if (sum == number) {
			System.out.println("This is perfect number : " + number);
		} else
			System.out.println("This is not perfect number : " + number);

	}

}
