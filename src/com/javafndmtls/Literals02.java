package com.javafndmtls;

public class Literals02 {

	public static void main(String[] args) {
		
		
		//Floating Literals
		
		float f1 = 10;
		float f2=0123;//octa covert int ,,int can convert float
		float f3=0x1234;
		
		float f4 = 0123.5f;//decimal point data not support octa
		float f5=0x1234f;//possible
		
//		float f6=0x223.43f;//Invalid hex literal number
		
		float f7 = 123f;
		float f8 = 0123f;//float ki octa undadhu print float value only
		System.out.println(f7);
		
		
		System.out.println(f2);
		System.out.println(f4);
		
	}

}
