package com.vcubetasksatlab;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
		NeonNumber.decimal(1010);
		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a number");
//		int n = sc.nextInt();
//		boolean status = NeonNumber1(n);
//
//		if (status)
//			System.out.println("The given number is neon number");
//		else
//			System.out.println("The given number is not given number");
//		sc.close();

	}

	static boolean NeonNumber1(int n) {
		boolean flag = false;
		int sum = 0;
		int squareNumber = n * n;
		int rem = 0;

		while (squareNumber > 0) {
			rem = squareNumber % 10;
			sum = sum + rem;
			squareNumber = squareNumber / 10;

		}
		if (n == sum)
			return true;

		return flag;
	}
	
	static void binary(int n) {
		String str="";
		int rem=0;
		
		while(n>0) {
			rem=n%2;
			n=n/2;
			str=rem+str;
		}
		System.out.println("Binary number of given number :"+str);
		
	}
	static void decimal(int n) {
		String str="";
		int rem=0;
		int sum=0;
		int i=0;
		
		while(n>0) {
			rem=n%2;
			n=n/2;
			
			if(rem==1)
				sum=sum+(int)(Math.pow(2, i));
			i++;
			
		}
		System.out.println("decimal number of given binary :"+sum);
		
	}

}
