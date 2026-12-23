package com.opps.inheritanceApplication;

public class HomeLoan extends Loan {

	public static void main(String[] args) {
		System.out.println("Main method started");
		System.out.println("Welcome to Bms Personal loan");

		HomeLoan hl = new HomeLoan();

		double salary = hl.getSalary();

		int age = hl.getCusAge();

		int cibil = hl.getCibilScore();

		if (salary >= 800000 && age >= 25 && (cibil >= 300 && cibil <= 900)) {

			System.out.println("Basic details valid now check personal details");

			if (hl.isPhoneValidOrNot() && hl.isAdharValid() && hl.isPanvalid()) {
				System.out.println("Details are good and loan got approval ");
				System.out.println("Your rate of intrest is : " + hl.getLoanrateOfInterest());

			} else {
				System.out.println("Something get wrong");
			}
		} else {
			System.out.println("Your loan got rejected");
		}

		System.out.println("Main method ended");
	}

}
