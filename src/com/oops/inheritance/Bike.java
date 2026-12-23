package com.oops.inheritance;

public class Bike extends Vehicle {
	
	void bikeModel() {
		System.out.println("Bike model is Duke");
	}
	
	void tiers( int a) {
		System.out.println("Bike tiers method called");
		System.out.println("Bike tiers is ceat tiers only");
		System.out.println(a);
	}

	public static void main(String[] args) throws InterruptedException {
		
		Bike bike = new Bike();
		
		bike.tiers(10);
		

		
//		Bike bike = (Bike)new Vehicle();//down-casting
//		
//		bike.bikeModel();
//		bike.tiers();//classcastexception
		
//		Object object = new Car();
//		
//		 Class a=object.getClass();
//		 
//		 System.out.println(a);
		
		
		
	}
	
	

}
