package com.oops.abstraction;

public abstract class Cat implements Animal {

	@Override
	public void run() {
		System.out.println("Cat can run slowly");

	}

	@Override
	public void walk() {
		System.out.println("Cat can walk stylely");

	}

	@Override
	public void eat() {
		System.out.println("Cat can eat chicken only");

	}

	@Override
	public void sleep() {
		System.out.println("Cat sleep 14 hours in day");

	}

	@Override
	public void jump() {
		System.out.println("Cat cannot jump");
		

	}
	public void show() {
		System.out.println("This is Cat show method");
	}

}
