package com.exceptionhandling;

import java.util.Scanner;

public class Exception01 {

	public static void main(String[] args) {
		System.out.println("Main start");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int a = sc.nextInt();
		System.out.println("Enter a number");
		int b = sc.nextInt();

		try {
			System.out.println(a / b);
		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println("Main ended");
		
		sc.close();

	}

}
