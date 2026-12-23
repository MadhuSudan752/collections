package com.accessmodifiersbyvcube;

public class Student {
	static {
		System.out.println("static method callsd");
	}
	 {
		System.out.println("instance method callsd");
	}

//	public static void main(String[] args) {
//		System.out.println("Main method started");
//	}

}
