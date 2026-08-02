package com.logicalstmts;

import java.util.Scanner;

// switch can accept String ,integer and enum

public class SwitchCase01 {

	public static void main(String[] args) {

//		int value = 20;
//		switch (value) {
//		case 20:
//			System.out.println("yes");
//			break;
//		case 10:
//			System.out.println("no");
//			break;
//		default:
//			System.out.println("Default block");
//		}
//		System.out.println("----------------------------------------------");
//		char value = 'G';
//		switch (value) {
//		case 'F' -> System.out.println("yes");//after 10 version no break
//		case 'M' -> System.out.println("no");
//		case 'G'->{
//			System.out.println("This is G block");
//			System.out.println("G only");
//		}
//		default -> System.out.println("Default block");
//		}
//		
//		System.out.println("----------------------------------------");
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a day");
//		String day = sc.nextLine();
//
//		switch (day.toLowerCase()) {
//		case "monday" -> System.out.println("lazy day");
//		case "tuesday" -> System.out.println("somy day");
//		case "wednessday" -> System.out.println("chicken day");
//		case "thursday" -> System.out.println("start happy day");
//		case "friday", "suturday", "sunday" -> System.out.println("weekend day");
//		default->System.out.println("enter valid day");
//		
//		
//		
//		
//		}
//		sc.close();
		
		
		System.out.println("Enetr ur operation");
		String symbol=sc.next();
		int a=20;
		int b=30;
		int result=0;
		
		switch(symbol) {
		
		case "+"-> result=a+b;
		case "-"-> result=a-b;
		case "/"-> result=a/b;
		
		}
		System.out.println(result);
		
		
		
		
		
		
		

	}

}
