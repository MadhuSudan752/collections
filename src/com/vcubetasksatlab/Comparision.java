package com.vcubetasksatlab;

public class Comparision {

	public static void main(String[] args) {

		int orderAmount = 1200;
		float stuPercentage = 75.23f;
		int age = 10;
		double balance = 3000;

		// order amount
		System.out.println("****************************************");
		if (orderAmount <= 400) {
			System.out.println("Nice we are ready to give dilivery without fee");
		} else {
			System.out.println("Uff we are say sorry ,So must need to pay extra charges");
		}

		System.out.println("*************************************");
		if (stuPercentage >= 75) {
			System.out.println("we are provided free seat to study");
		} else {
			System.out.println("Must need to pay the tution fee");
		}
		System.out.println("***********************************");
		if (age > 12) {
			System.out.println("You are buy the ticket");
		} else {
			System.out.println("No need to buy the ticket");
		}
		System.out.println("*****************************");
		if (balance >= 1000) {
			System.out.println("U can see the your bank balnce");
		} else {
			System.out.println("Sorry we do not provide any requiremetns to see the your balance");
		}

	}

}
