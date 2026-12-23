package com.oops.inheritance;

public class Bus extends Vehicle {

	void glasses() {
		System.out.println("Bus glass method called");

		System.out.println("Bus glasses only use two layers");
	}

	public static void main(String[] args) {
		System.out.println("Bus main method started");

		Bus bus = new Bus();

		bus.engine();
		System.out.println();

		bus.tiers(10);
		System.out.println();

		bus.capacity();
		System.out.println();

		bus.glasses();
		System.out.println();
		bus.color();

	}

}
