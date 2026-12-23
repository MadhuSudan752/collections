package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Passenger {

	static Scanner sc = new Scanner(System.in);

	int id;
	int seatNo;
	String name;
	int age;
	
	 

	public Passenger(int id, String name, int age, int seatNo) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.seatNo = seatNo;
	}

	public static void main(String[] args) {
		System.out.println();

		System.out.println("Main method started");

		try {

			System.out.println("enter passenger 1 details");
			System.out.println("Enter passenger name");
			String name = sc.nextLine();

			System.out.println("Enter passenger id");
			int id = sc.nextInt();
			System.out.println("enter passenger age");
			int age = sc.nextInt();

			System.out.println("Enter seat number");
			int seatNo = sc.nextInt();

			Passenger ps1 = new Passenger(id, name, age, seatNo);
			System.out.println("**************************************");
			System.out.println("enter passenger 2 details");
			System.out.println("Enter passenger name");
			String name1 = sc.next();

			System.out.println("Enter passenger id");
			int id1 = sc.nextInt();
			System.out.println("enter passenger age");
			int age1 = sc.nextInt();

			System.out.println("Enter seat number");
			int seatNo1 = sc.nextInt();
			Passenger ps2 = new Passenger(id1, name1, age1, seatNo1);

			Passenger[] arr = { ps1, ps2 };
			int count = 1;

			for (Passenger details : arr) {
				System.out.println("Passenger" + count++ + "detalis");
				System.out.println();
				System.out.println("Passenger name: "+details.name);
				System.out.println("Passenger id: "+details.id);
				System.out.println("passenger age: "+details.age);
				System.out.println("Passenger seatNo: "+details.seatNo);
				System.out.println();

			}

		} catch (ArithmeticException e) {
			System.out.println("int ArithmeticException");
			System.out.println(e.getMessage());
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("int ArrayIndexOutOfBoundsException");
			System.out.println(e.getMessage());
		} catch (NumberFormatException e) {
			System.out.println("int NumberFormatException");
			System.out.println(e.getMessage());
		} catch (StringIndexOutOfBoundsException e) {
			System.out.println("int StringIndexOutOfBoundsException");
			System.out.println(e.getMessage());
		} catch (InputMismatchException e) {
			System.out.println("in InputMismatchException");
		}

		System.out.println("Main method ended");

	}

}
