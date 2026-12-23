package com.oops.polymorphism;

public class MethodOverLoa03 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		System.out.println("Area of triangle is : " + findArea(20.3, 43.8));
		System.out.println("Area od cicle is : " + findArea(26));
		System.out.println("Area of rectangle is : " + findArea(12f, 53f));
		System.out.println("Area of square is : " + findArea(5));

	}

	static double findArea(double base, double height) {
		return 0.5 * base * height;
	}

	static double findArea(float lenght, float breadth) {
		return lenght * breadth;
	}

	static double findArea(double r) {
		return Math.PI * r * r;
	}

	static int findArea(int side) {
		return side * side;
	}

}
