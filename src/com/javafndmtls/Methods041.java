package com.javafndmtls;

public class Methods041 {
	int id;
	String name;
	int age;

	public static void main(String[] args) {
		System.out.println("main method started");

		Methods041 m41 = new Methods041();
		System.out.println(m41.mt1());
		System.out.println(m41.mt2());

		Methods041 m42 = new Methods041();
		m42.id = 101;
		m42.age = 12;
		m42.name = "madhu";
		System.out.println(m42.getStudInfo(m42).age);
		System.out.println(m42.getStudInfo(m42).id);
		
		Methods041 m44=m42.getStudInfo(m42);
		System.out.println(m44.age);

	}

	int mt1() {// char can int -------------- int can char
		return 'A';
	}

	char mt2() {
		return 122;
	}

	/*
	 * 
	 * method lo chala args pampinchali ante manma object ni pampinchali and object
	 * ki variable
	 */

	Methods041 getStudInfo(Methods041 mm42) {

		return mm42;//atri method

	}

}
