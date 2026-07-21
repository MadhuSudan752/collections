package com.javafndmtls;

import java.util.Scanner;

public class Methods04 {
	static Scanner sc = new Scanner(System.in);
	int a = 10;

	double areaOfTriangle(double base, double height) {
		return 0.5 * base * height;
	}

	double areaOfCircle(double r) {

		double pi = Math.PI;
		return pi * r * r;
	}

	public static void main(String[] args) {
		System.out.println("Main method started");

		Methods04 m4 = new Methods04();

		System.out.println(m4.addition() + m4.addition2());
		System.out.println(m4.name());
		System.out.println(m4.isPassed());
//		System.out.println(m4.gender());

		int add2 = m4.addition();
		System.out.println(add2);

//		System.out.println(20 + 20 + "madhu");
//		System.out.println("sudan" + 20 + 20 + "madhu");
//		

		// area os triangle code
//		System.out.println("enter base");
//		double base = sc.nextDouble();
//		System.out.println("enter height");
//		double height = sc.nextDouble();
//		System.out.println("area of triangle is : " + m4.areaOfTriangle(base, height));

		// area of circle

		System.out.println(" Area of circle is :" + m4.areaOfCircle(5));
	}

	int addition() {
//		System.out.println(a);
		return 10 + 13;
	}

	int addition2() {
//		System.out.println(a);
		return 10 + 13;
	}

	String name() {
		return "madhusudan";
	}

	boolean isPassed() {
		return true;
	}

	char gender() {
		System.out.println("Enter your gender");
		char g = sc.next().charAt(0);//
		return g;
	}

}
