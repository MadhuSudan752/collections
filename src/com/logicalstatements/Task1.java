package com.logicalstatements;

import java.util.Scanner;

public class Task1 {
	static long accNumber = 123456;
	static int atmPin = 7250;
	static long dailyWithDrawLimit = 5000;
	static long balance = 10000;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your atm pin");
		int enterPin = sc.nextInt();
		if (atmPin == enterPin) {
			System.out.println("Pin verify successful");
			System.out.println("Withdraw ammount ?");
			long withdraw = sc.nextLong();

			if (dailyWithDrawLimit > withdraw) {

				new Task1().withDraw(withdraw);
				System.out.println("withdrw successful");
				System.out.println("The current balance is : " + balance);

			}else {
				System.out.println("Sorry u cannot withdraw the ammount");
			}

		} else {
			System.out.println("Invalid pin");
		}

	}

	public void withDraw(long amount) {

		balance = balance - amount; 
	}

}
