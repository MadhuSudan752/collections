package com.javafndmtls;

public class DataTypes02 {

	public static void main(String[] args) {

		long l = 123455646454665467L;// l or L two are valid
		// when you are store more than int value u must use long
		// must need to l at the end of value

		long l1 = 9223372036854775807L;// maximum value of long

		long l2 = 20;// implicit type casting small store in big datatype

		System.out.println("long value : " + l);
		System.out.println(l2);
		int i = (int) 123345675745464L;

		int s = (short) 123456654;

		// by default decimal point data is double
		// only for long float and double
		double d1 = 63664274674.8467345763d;// you can keep d at the end of value of double

		System.out.println("int value : " + i);
		float f = 1234.326453635465356462f;
		System.out.println("float value : " + f);
		float f1 = 123456789L;// print exponentiol terms 1.2345679E8
		System.out.println("float value :" + f1);

		// float 5 to 6 decimal points
		// double for 14 to 15 decimal points

		double d = 1234.56342756374265634756736;

		System.out.println("double value :" + d);

		double d3 = 1900;// int to double
		double d4 = 534f;// float to double

		char a = 'h'; // 2 byts >>> 16 bits

		// char value start from 0 to max 32768 + 32767 = 65535

		System.out.println("char value : " + a);
		char as = 97;
		System.out.println("ascii codes : " + as);// american statndard code for information interchange

		// a=97 b=98 ........z=122
		// A=65 Z=90

		char c4 = '\u0043';// unicode values
		System.out.println("unicode value :" + c4);
		char c5 = 634;
		System.out.println("char zank characters :" + c5);// more than 127 number after 127 are zank characters

		char c2 = 85;
		System.out.println("char value ascii : " + c2);

//		int i2=(int)423423572L;

		int i4 = 'a';// char to int implicite type casting

		System.out.println(i4);

		boolean boo = true;
		if (boo) {
			System.out.println("Data types are easy");
		}
		
//		boolean boo1=false;

	}

}
