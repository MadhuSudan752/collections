package com.exceptionhandling;

import java.util.Scanner;

public class Age {

	public static void main(String[] args) throws AgeException {
		System.out.println("Main method started");

		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter your age");
			int age = sc.nextInt();

			if (age >= 18) {
				System.out.println("Register successfully");
			} else {

				throw new AgeException("Age below 18");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println("Main method ended");

	}

}
