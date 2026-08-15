package com.logicalstmts;

public class ForLoop02 {

	public static void main(String[] args) {

		System.out.println("main method started");

		int a = 10;

		if (a > 5) {
			System.out.println("Hello");
		}
		System.out.println("---------------------------------------");

		for (double b = 10; b < 30;b+=2.5) {

			System.out.println("Hello1 "+b);
		}
		
		System.out.println("-----------------------------------------");
		
		
		for(char c=65;c<91;c++) {
			System.out.println(c);
		}
		

		System.out.println("main method ended");
	}

}
