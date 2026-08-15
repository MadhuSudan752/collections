package com.vcubetasksatlab;

public class BinaryToDecimal {

	public static void main(String[] args) {
//		int a=1010;
//		
//		String str=a+"";
//		System.out.println(str.length());

//		int b=10101;
//		String str1=Integer.toString(b);
//		System.out.println(str1.length());
//		
//		int c=1272;
//		String str2=String.valueOf(c);
//		System.out.println(str2.length());
//		
		// System.out.println(str.charAt(0));

		String str = "1010001";
		int sum = 0;
		int j = 0;
		for (int i = str.length() - 1; i >= 0; i--) {
			int x = str.charAt(i) - '0';

			if (x == 1) {
				sum = sum + (int) Math.pow(2, j);
			}
			j++;

		}
		System.out.println(sum);

	}

}
