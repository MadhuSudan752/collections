package com.arrays2;

import java.util.Iterator;

public class Arrays012 {

	public static void main(String[] args) {
		int[] array = new int[5];
		array[1]=22;
		array[2]=2;
		
		for (int i : array) {
			System.out.println(i);//print default values '0'
			
		}
		System.out.println("---------------------------------------------------");
		
		String[] names = new String[5];//String array
		
		names[0]="Madhu";
		names[1]="Sudan";
		names[2]="Bms";
		names[3]="Bandari";
		names[4]="Madhusudan";
		
		for (int i = 0; i < names.length; i++) {
			System.out.print(names[i]+" ");
			
		}
		
	}

}
