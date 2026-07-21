package com.javafndmtls;

public class Constructor02 {

	int id;
	String name;
	double sal;
	long phone;

	Constructor02() {// no-arg constructor
		System.out.println("no-arg constructor called");
		
		this.id = 101;
		name = "madhu";
		sal = 100000;
		phone = 9396752;
	}

	Constructor02(int a, int b) {
		int sum = a + b;
		System.out.println(sum);
	}

	Constructor02(int id, String name, int sal, int phone) {
		
		Constructor02 c1=new Constructor02();
		
		c1.id = id;
		c1.name = name;
		this.sal = sal;
		this.phone = phone;
	}

	public static void main(String[] args) {

		// below obj create with the help of default constructor
//		Constructor02 c2 = new Constructor02();
//		c2.show();
//		Constructor02 c3 = new Constructor02(12,34);
//		c3.show();
		Constructor02 c4 = new Constructor02(102, "sudan", 10010101, 545454);
		c4.show();
		//System.out.println(c4.phone);
	}

	void show() {

		System.out.println("************Employee info*********************");
		System.out.println("emp id : " + id);
		System.out.println("emp name : " + name);
		System.out.println("emp sal : " + sal);
		System.out.println("emp phone : " + phone);
	}

}
