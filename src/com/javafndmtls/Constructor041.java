package com.javafndmtls;

public class Constructor041 {
	String brand;
	String model;
	double price;
	String color;
	int year;

	Constructor041() {
		this("unknown");
		System.out.println("no args constructor ***********************");

	}

	Constructor041(String brand) {
		this(brand, "unknown");
		System.out.println("one arg ****************************");

	}

	Constructor041(String brand, String model) {
		this(brand, model, 1000);
		System.out.println("two args **********************");
	}

	Constructor041(String brand, String model, int price) {
		this(brand, model, price, "unknown");
		System.out.println("three args8*****************************");
	}

	Constructor041(String brand, String model, int price, String color) {
		System.out.println("four args***************************");
		this.brand = brand;
		this.model = model;
		this.price = price;
		this.color = color;
	}

	public static void main(String[] args) {
		System.out.println("main method started");

		Constructor041 c41 = new Constructor041();
		c41.bikeInfo();

		Constructor041 c4 = new Constructor041("mnb");
		c4.bikeInfo();

		Constructor041 c42 = new Constructor041("madhu", "1er2");
		c42.bikeInfo();

		Constructor041 c43 = new Constructor041("sudan", "1rt2", 1234);
		c43.bikeInfo();

		Constructor041 c44 = new Constructor041("bms", "1ty2", 5909, "blue");
		c44.bikeInfo();

		System.out.println("main method ended");
	}

	void bikeInfo() {
		System.out.println("***************Bike Info*********************");
		System.out.println("Brand of bike : " + brand);
		System.out.println("model of bike : " + model);
		System.out.println("price of bike : " + price);
		System.out.println("color of bike : " + color);
		System.out.println("year of bike : " + year);
	}

}
