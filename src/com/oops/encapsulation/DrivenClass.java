package com.oops.encapsulation;

import java.util.Scanner;

public class DrivenClass {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		Bank bank = new Bank();
		System.out.println("welcome to our Bank");

		bank.setId(101);
		bank.setName("Madhu");
		System.out.println("Enter your atmpin");
		int atmpin = sc.nextInt();
		if (bank.atmVar(atmpin)) {
			System.out.println("Enter your withdraw amount");
			double withdrabal = sc.nextDouble();
			bank.setWithDraw(withdrabal);

		}

	}

}
