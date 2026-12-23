package com.coll.camparableandcomparator;

public class Mobile {

	String model;
	String brand;
	double price;

	public Mobile(String model, String brand, double price) {

		this.model = model;
		this.brand = brand;
		this.price = price;
	}

	@Override
	public String toString() {
		return "Mobile [model=" + model + ", brand=" + brand + ", price=" + price + "]";
	}

}
