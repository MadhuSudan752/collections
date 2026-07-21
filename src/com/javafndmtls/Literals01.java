package com.javafndmtls;

public class Literals01 {
	// literal is a constant value which are storing into a variable

	/*
	 * In java we have 6 types of literals:
	 * 
	 * 1 Integral literals 2 Floating literals 3 Char literals 4 Boolean literals 5
	 * String literals 6 Null literals
	 */

	public static void main(String[] args) {

		System.out.println("wellcome");
		// 1) Decimal Literals base 10 ------------>0 to 9
		int a1 = 10;
		int a2 = 123;
		System.out.println(a2);

		// 2)  Octal Literals base 8 ----------------> 0 to 7
		// Octal statr with 0(zero)

		int a3 = 0123;// 0*8^3+ 1*8^2 + 2*8^1 + 3*8^0 =83
		int a4 = 064562;
		System.out.println(a4);

		// 3) Hexa decimal literals
		// Hexa decimal literals start with 0X or 0x
		// hexa decimal base is 16 -----------------> 0 to 9 and a to f/ A to F
		// a=10 b=11 c=12 d=13 e=14 f=15
		int h = 0x123; // 0*16^3+1*16^2+2*16^1+3*16^0 -------->291

		int h1 = 0x1a2b;

		System.out.println(h1);
		
		
		Literals01 literals01 = new Literals01();//4517d9a3
		
		int x=0x4517d9a3;
		System.out.println(x);
		System.out.println(literals01.hashCode());
		System.out.println(literals01);
		
		
		
		// 4) Binary Literals base is 2 ----> 0 to 1
		//binary values start with 0b or 0B
		
		int bi = 0b10110;// 1*2^4+0*2^3+1*2^2+1*2^1+0*2^0
		
		System.out.println(bi);
		
		
		
		
		
		
		

	}

}
