package com.multithreading;

public class TestDemo7 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		
		while(true) {
			try {
				int c=10/0;
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		
//		System.out.println("Main method ended");
	}

}
