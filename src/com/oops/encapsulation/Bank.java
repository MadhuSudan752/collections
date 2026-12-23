package com.oops.encapsulation;

import java.util.Scanner;

public class Bank {
	static Scanner sc = new Scanner(System.in);
	private int id;
	private String name;
	private double balance = 10000;
	private int atmPin = 7250;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double checkBal() {

		return balance;
	}

	public boolean atmVar(int atmPin) {
		if (this.atmPin == atmPin) {
			System.out.println("Atm varifieded");
			return true;

		} else {
			System.out.println("Invalid atm pin");
		}
		return false;
	}

	public void setWithDraw(double withDraw) {

		if (withDraw <= balance) {
			balance -= withDraw;
			System.out.println("Withdraw successful And current Bal is :" + checkBal());
			System.out.println("Thankyou");
		} else {
			System.out.println("Insuffient Balance And check balnce");
			System.out.println("If you want to check balance ?");
			System.out.println("Press X to check balnce And press Anything to exit except x");
			String con = sc.next();
			if (con.equalsIgnoreCase("X"))
				System.out.println(checkBal());
			else
				System.out.println(" Existed And Thankyou");

		}

	}
}
