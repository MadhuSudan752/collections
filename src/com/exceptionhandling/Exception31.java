package com.exceptionhandling;

public class Exception31 {

	public static void main(String[] args) {
		System.out.println("main start");

		String s = "123";
		int i = Integer.parseInt(s);
		System.out.println(i);

		String s1 = "one";
//		int j=Integer.parseInt(s1);
//		System.out.println(j);//NumberFormatException: 

		System.out.println(0.0 / 0.0);
		System.out.println(10.0 / 0.0);
//		System.out.println(10%0);//AE

		System.out.println(7 / 10);

		String s2 = null;
		System.out.println(s2);
		
		System.out.println("null".equals(s2));

		System.out.println("main end");
	}

}
