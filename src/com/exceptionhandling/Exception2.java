package com.exceptionhandling;

public class Exception2 {

	public static void main(String[] args) {
		System.out.println("Main method started");

		try {
			String s = null;
			System.out.println(s.length());

			String s1 = "null";
			System.out.println(s1.length());
		} catch (Exception e) {
			System.err.println("in try");
			e.printStackTrace();
		}
		
		System.out.println("Main method ended");
	}

}
