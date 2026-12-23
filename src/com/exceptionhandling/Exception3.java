package com.exceptionhandling;

import java.util.InputMismatchException;

public class Exception3 {

	public static void main(String[] args) {

		System.out.println("Main start");

		try {
			System.out.println(10 / 0);

		} catch (ArithmeticException e) {
			System.out.println("in ari ");
		} catch (InputMismatchException a) {
			System.out.println("In mis input");
		}
		
		
		

		System.out.println("Main end");

	}

}
