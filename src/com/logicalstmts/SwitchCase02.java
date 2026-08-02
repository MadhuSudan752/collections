package com.logicalstmts;

import java.util.Scanner;

public class SwitchCase02 {

	// yield
	// nested switch
	// yield vs break vs return
	// switch as return value

	// wap vegatable or fruit market

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a category");
		String catg = sc.next();
		String yc = "";

		switch (catg) {

		case "veg" -> {
			int totalPrice=0;
			
			do {
				System.out.println("Enter a item");

				String item = sc.next();
				switch (item) {
				case "tomoto" -> {
					int price = 100;
					System.out.println("Tomoto is available and the price is : " + price);
					totalPrice+=price;
				}
				case "potato" -> {
					int price = 30;
					System.out.println("potato available the price is : " + price);
					totalPrice+=price;
				}
				case "leaves" -> {
					int price = 50;
					System.out.println("leaves price is : " + price);
					totalPrice+=price;
				}
				default -> System.out.println("you item has not available");

				}
				System.out.println("continue to Y or exit to x");
				yc = sc.next();
			} while (yc.equalsIgnoreCase("Y"));
			System.out.println("Total price for vegatables : "+totalPrice);
			System.out.println("exit!!");
		}

		case "fru" -> {
			do {
			System.out.println("Enter a fruit");
			String fruite = sc.next();
			switch (fruite) {
			case "apple" -> {
				int price = 100;
				System.out.println("apple is available and the price is : " + price);
			}
			case "mango" -> {
				int price = 30;
				System.out.println("manogo available the price is : " + price);
			}
			case "drogen" -> {
				int price = 50;
				System.out.println("drogen price is : " + price);
			}
			default -> System.out.println("you item has not available");

			}
			System.out.println("continue to Y or exit to x");
			yc = sc.next();
			} while (yc.equalsIgnoreCase("Y"));
			System.out.println("exit!!");
		}
		default -> System.out.println("entered field no available");

		}
	}
}
