package com.vcubetasksatlab;

public class SwaapTwoNumbers {

	public static void main(String[] args) {

		int a = 150;
		int b = 240;

		System.out.println(a ^ b);
		int temp = a ^ b;
//		a=a+b;
//		b=a-b;
//		a=a-b;

//		int temp=a;
//		a=b;
//		b=temp;

//		System.out.println(a ^ temp);
//		System.out.println(b ^ temp);
		a = a ^ temp;
		b = b ^ temp;

		System.out.println(a);
		System.out.println(b);

//		System.out.println(a^b);

	}

}
