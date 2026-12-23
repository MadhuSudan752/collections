package com.multithreading;

public class TestDemo5 extends X {

	public static void main(String[] args) throws Exception {
		X x = new X();
		x.sum();

	}

	@Override
	public void sum() {

	}

}

class X {
	public void sum() throws Exception {
		System.out.println("Sum method");
	}
}