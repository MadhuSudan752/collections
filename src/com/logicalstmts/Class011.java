package com.logicalstmts;

import java.util.Scanner;

public class Class011 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name");
		String name = sc.nextLine();

		if (name.length() > 15) {
			System.out.println("no to length");
		} else {
			System.out.println("you can perform");
		}

		int number = 25;
		if (number == 20) {
			System.out.println("Oh sorry");
		} else if (number == 39) {
			System.out.println("Oh sorry");
		} else if (number == 29) {
			System.out.println("Oh sorry");

		} else if (number == 10) {
			System.out.println("Oh good");
		} else if(number>20 && number<30) {
			System.out.println("Umma");
		}
		
		else {
			System.out.println("nothing more");
		}
	}

}
