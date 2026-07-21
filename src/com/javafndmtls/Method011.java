package com.javafndmtls;

public class Method011 {

	double balance = 10000;

	void checkBalance() {
		System.out.println("checkbalance is called");
		System.out.println("the current balance is : " + balance);
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Method011 m1 = new Method011();
		m1.checkBalance();
		m1.deposite(5000);
	
		m1.withdraw(6000);
		
		System.out.println("main method ended");
		
		System.out.println(m1.print(10,10));

	}

	void deposite(double balance) {

		this.balance += balance;
		System.out.println("deposite amount : "+balance);
		
		checkBalance();
	}

	void withdraw(double balance) {
		this.balance -= balance;
		System.out.println("withdraw successful : "+balance);
		checkBalance();
	}
	
	
	int print(int a,int b) {
		return a+b;
	}

}
