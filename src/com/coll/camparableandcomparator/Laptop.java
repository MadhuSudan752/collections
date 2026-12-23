package com.coll.camparableandcomparator;

public class Laptop implements Comparable<Laptop> {
	
	String model;
	String brand;
	double price;
	public Laptop(String model, String brand, double price) {
	
		this.model = model;
		this.brand = brand;
		this.price = price;
	}
	
	@Override
	public String toString() {
		return "Laptop [model=" + model + ", brand=" + brand + ", price=" + price + "]";
	}

	@Override
	public int compareTo(Laptop obj) {
		
//		if(this.price>obj.price) {
//			return 1;
//		}else if(this.price<obj.price) {
//			return -1;
//		}else {
//			return 0;
//		}
		
		return this.brand.compareTo(obj.brand);
		
	}
	

}
