package com.oops.abstraction;

public class DrivenClassForAnimal {

	public static void main(String[] args) {

		Cat cat2 = new Cat2();
		System.out.println("***************Cat Info*******************");
		cat2.run();
		cat2.eat();
		cat2.walk();
		cat2.jump();
		cat2.sleep();
//		cat2.show();
//		cat2.print();
	}

}
