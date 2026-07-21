package com.javafndmtls;

import java.util.Scanner;

public class Methods03 {

	public static void main(String[] args) {
		//inputMismatchedException

		System.out.println("Methods Third class");

		Methods03 m3 = new Methods03();
//		System.out.println(m3.add(10,20));
//		System.out.println(m3.add2())
		
		Scanner sc = new Scanner(System.in);// Scanner class have no-arg constructor
		System.out.println("Enter your  first name");
		String name = sc.nextLine();
		System.out.println("Enter your last name");
		String name2 = sc.nextLine();
		m3.getName(name, name2);//call method
		System.out.println("Enter your age");
		int age = sc.nextInt();
		m3.getAge(age);//call method
		System.out.println("Enter your height");
		float height = sc.nextFloat();
		m3.getHeight(height);//call method
		System.out.println("Enter your weight");
		float weight = sc.nextFloat();
		m3.weight(weight);//call method
		
		System.out.println("Enter your Proper");
		sc.nextLine();//extra nextLine() is avoid the enter the values to below statement
		String city=sc.nextLine();
		
		m3.getCity(city);
		
		
		System.out.println("Prgm ended");
		
		/*sc.float and sc.double tharvathe sc.nextLine unte most of 
		 * the times skip chesthadhi so dhanni avoid cheyyali ante
		 * 
		 * extre nextLine rayadam better
		 * 
		 * ex:
		 * sc.nextLine()
		 * String name =sc,nextLine()
		 * 
		 * 
		 * 
		 * 1)  char --------> sc.next().charAt()  --------method chaining
		 * 
		 * */


	}
	
	void getCity(String city) {
		
		System.out.println("My proper is : "+city);
		
	}

	void getAge(int age) {
		System.out.println("my old is : " + age);
	}

	int add(int a,int b) {//with return + args

		return a + b;

	}

	float add2() {//with return and no args

		return 10 + 20;

	}

	void getName(String fname, String lname) {//no return and with args

		System.out.println("Full name is : " + fname + " " + lname);

	}

	void getHeight(float height) {
		System.out.println("The height id :" + height);
	}

	void weight(float weight) {
		System.out.println("the weight is : " + weight);
	}

}
