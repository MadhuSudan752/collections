package com.oops.abstraction;

public abstract class Monkey implements Animal {
	@Override
	public void run() {
		System.out.println("Dog can run speed");

	}

	@Override
	public void walk() {
		System.out.println("Dog can walk differently");

	}

	@Override
	public void eat() {
		System.out.println("Dog eat anything");

	}

	@Override
	public void sleep() {
		System.out.println("Dog sleep some times only");

	}

	@Override
	public void jump() {
		System.out.println("Dog cannot jump");

	}

}
