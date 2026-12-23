package com.oops.inheritance;

public class InheritanceTypes01 {

	public static void main(String[] args) {

		BabyDog bg = new BabyDog();

		bg.sound();
		bg.anomalInfo();
		bg.dogInfo();
		bg.babyDogInfo();

	}

}

class Animal {

	void anomalInfo() {
		System.out.println("Animal method called");
	}

	void sound() {
		System.out.println("Every animal can sound");
	}
}

class Dog extends Animal {// Single inheritance

	@Override
	void sound() {
		System.out.println("Dog can sound Bow Bow");
	}

	void dogInfo() {
		System.out.println("Dog method called");
	}

}

class BabyDog extends Dog {

	void babyDogInfo() {
		System.out.println("Baby Dog method called");
	}

	@Override
	void sound() {
		System.out.println("Baby dog meow meow");
	}
}
