package com.opps.inheritanceApplication;

import java.util.Scanner;

public class Loan {
	static Scanner sc = new Scanner(System.in);

	boolean isPhoneValidOrNot() {
		System.out.println("Enter your mobile number : ");

		String phone = sc.next();

		return phone.matches("[6-9]{1}[0-9]{9}");// regular expression
	}

	boolean isAdharValid() {
		System.out.println("Enter your aadhar : ");

		String aadhar = sc.next();

		return aadhar.matches("[1-9]{1}[0-9]{11}");

	}

	boolean isPanvalid() {
		System.out.println("Enter your pan details : ");

		String pan = sc.next();

		return pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}");
	}

	int getCibilScore() {
		System.out.println("enter your cibil score : ");

		int cibil = sc.nextInt();
		return cibil;
	}

	double getLoanrateOfInterest() {
		double roi = 8.4;

		int cibil = getCibilScore();

		if (cibil >= 300 && cibil <= 549) {
			System.out.println("Poor applicable rejected,and high interest");
			roi = roi + 4.5;

		} else if (cibil >= 550 && cibil <= 699) {
			System.out.println("Fair score");
			roi += 2.0;
		} else if (cibil >= 700 && cibil <= 749) {
			System.out.println("Good cibil score");
			roi += 1.5;
		} else if (cibil >= 750 && cibil <= 900) {
			System.out.println("Excellent score");
			roi += 0.5;

		} else {
			System.out.println("Inalid cibil information");
			System.out.println("Please visit your branch bank");
			roi += 10.0;
		}

		return roi;

	}
	double getSalary() {
		System.out.println("Enter Your  salary : ");

		double salary = sc.nextDouble();
		return salary;
	}

	int getCusAge() {
		System.out.println("Enter age : ");

		int age = sc.nextInt();
		return age;
	}

}
