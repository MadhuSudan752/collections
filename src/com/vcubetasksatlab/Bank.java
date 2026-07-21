package com.vcubetasksatlab;

public class Bank {
	// based on copy constructor
	String name;
	long accNumber;
	double balance;
	String branch;

	Bank() {
		//

	}

	public Bank(String name, long accNumber, double balance) {
		this.name = name;
		this.accNumber = accNumber;
		this.balance = balance;
	}

	public Bank(String name, long accNumber, Bank b) {
		this.name = name;
		this.accNumber = accNumber;
		this.balance = b.balance;

	}

	public Bank(Bank b) {
		this.name = b.name;
		this.accNumber = b.accNumber;
		this.balance = b.balance;

	}

	public static void main(String[] args) {

		Bank bank1 = new Bank("sudan", 908798, 5000);
		bank1.holderInfo();
		Bank bank2 = new Bank("madhu", 4544673, bank1);
		bank2.holderInfo();
		Bank bank3 = new Bank("Bms", 74376, bank2);
		bank3.holderInfo();
		Bank bank4 = new Bank(bank3);
		bank4.holderInfo();

	}

	void holderInfo() {
		System.out.println("***************************************");
		System.out.println("Account holder name : " + name);
		System.out.println("Account number : " + accNumber);
		System.out.println("Account balance  : " + balance);
//		System.out.println("Account branch  : " + branch);
	}

}
