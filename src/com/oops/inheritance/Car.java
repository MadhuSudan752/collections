package com.oops.inheritance;

public class Car extends Vehicle {
	
	void carModel() {
		System.out.println("Bmw model carr");
	}
	void engine() {
		System.out.println("Car engine method called");
		System.out.println("Car engine has only one layer");
	}

	public static void main(String[] args) {
//		Car car = new Car();
//		
//		car.engine();
//		System.out.println();
//		
//		car.tiers();
//		System.out.println();
//		
//		car.capacity();
//		System.out.println();
//		
//		car.glasses();
//		System.out.println();
//		
//		 car.color();
		
		
		Vehicle vehicle=new Car();//point parent and excutes child if any method ovverride
		//up-casting
		
		vehicle.capacity();
		vehicle.engine();
		 
		 
		 
		 
	}

}
