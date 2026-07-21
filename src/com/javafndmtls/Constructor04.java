package com.javafndmtls;


//Driver class
public class Constructor04 {

	/*
	 * 1) constructor chaining>>>>>>>>>>:calling one constructor into another
	 * constructor(for code reusability) cnts
	 * 
	 * 2)why call const into another const >>>>>>>>>>:to avoid duplicate
	 * initilazation in cnstrs
	 * 
	 * 3) way of conts chaining >>>>>>>>>>:this() vs super()
	 * 
	 * this() is used to call current class cnstrs super() is used to call super
	 * call cntrs
	 * 
	 * note : this() and super() we cannot use in methods only in cntrs
	 * 
	 * 
	 */

	public static void main(String[] args) {

		Car car = new Car();

		car.print();
		System.out.println(car.brand);
	}
	/*
	 * IS A relationship
	 * 
	 * 
	 */
}
//
class vehicle {
	String brand = "awm";
	long price = 10292;

	void show() {
		System.out.println("show method in super");
	}

}

class Car extends vehicle {

	String brand = "kiaa";
	long price = 10001;

	void print() {

		System.out.println("print method in child");
		System.out.println(super.brand);
		System.out.println(this.brand);
	}

}
