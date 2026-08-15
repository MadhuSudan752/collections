package com.dsa;

public class DsaClass01 {

	public static void main(String[] args) {
		int[] arr = { 12, 3, 43, 21, 8 };
//		for (int i : arr) {
//			System.out.println(i);
//		}
		
		String[] names = {"madhu","sudan","bandari"};
		char[] ch = {'a','b','g','y'};
		boolean[] bool = {true,true,false,true};
		
		System.out.println(names);
		System.out.println(arr);
		System.out.println(ch);//print collection of elements
		System.out.println(bool);

	}

	static void method() {
		int sum = 0;// jvm not provide the default values to local variable
		System.out.println(sum);
	}

}
