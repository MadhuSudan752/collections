package com.interfacepractice;

//import Basics.com.TypeConversion;

public class HpLaptop implements laptop {

	public void processor() {
		System.out.println("hp must be i5 processor");
	}

	public void grphicCard() {
		System.out.println("hp intel graphic card");
	}

	public void ssd() {
		System.out.println("hp ssd 512");
	}

	public void i5() {
		System.out.println("hp 10 crore threds must");
	}

	public void extraFeature() {
		System.out.println("provide high performence laptop");
	}

	public void printer() {
		System.out.println("hp printer code");
	}

	@Override
	public void security() {
		System.out.println("hp security code");
	}

}
