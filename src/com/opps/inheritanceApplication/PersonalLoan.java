package com.opps.inheritanceApplication;

import java.util.Scanner;

public class PersonalLoan extends Loan{
	
	void getPersonalLoanInfo() {
		System.out.println("All the personal doc verified successfully");
	}


	public static void main(String[] args) {
		System.out.println("Main method started");
		System.out.println("Welcome to Bms Personal loan");

		PersonalLoan pl = new PersonalLoan();

		double salary = pl.getSalary();

		int age = pl.getCusAge();

		int cibil = pl.getCibilScore();

		if (salary >= 900000 && age >= 26 && (cibil >= 300 && cibil <= 900)) {

			System.out.println("Basic details valid now check personal details");

			if (pl.isPhoneValidOrNot() && pl.isAdharValid() && pl.isPanvalid()) {
				System.out.println("Details are good and loan got approval ");
				System.out.println("Your rate of intrest is : " + pl.getLoanrateOfInterest());

			} else {
				System.out.println("Something get wrong");
			}
		} else {
			System.out.println("Your loan got rejected");
		}

		System.out.println("Main method ended");
	}

	

}
