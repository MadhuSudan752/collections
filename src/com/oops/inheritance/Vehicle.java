package com.oops.inheritance;

public class Vehicle {
	
	void color() {
		System.out.println("parent color method called");
		System.out.println("The vehicle default color is Black");
	}
	  void engine() {
		System.out.println("parent engine method called");
		System.out.println("The vehicle engine must have two layers");
	}
	void tiers(int a) {
		System.out.println("parent tiers method called");
		System.out.println("vehicle tiers must use mrf only");
	}
	void glasses() {
		System.out.println("parent glasses method called");
		System.out.println("Glasses have only five layers");
	}
	 void capacity() {
		System.out.println("parent capacity method called");
		System.out.println("car capacity only 1000 below");
	}

}
