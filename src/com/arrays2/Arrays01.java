package com.arrays2;

import java.util.Arrays;

public class Arrays01 {

	public static void main(String[] args) {
		
		int[] arr = new int[] {1,2,3,4,5};
		System.out.println(arr.length);
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		System.out.println("**************************************");
		
		int[] array = new int[5];
		
		System.out.println(array[0]);//jvm provide default value '0'
		System.out.println(array[1]);
		
		System.out.println("**************************************");
		
		int[] ages=new int[5];//array of integer ages
		
		ages[0]=1;
		ages[0]=2;
		ages[0]=33;
		
		ages[1]=23;
		ages[2]=13;
		ages[3]=20;
		ages[4]=18;
		
		System.out.println(ages[0]);
		
		for(int i=0;i<ages.length;i++) {
			System.out.println(ages[i]);
		}
		 System.out.println("************************************");
		for (int age : ages) {//1.5 introduced  
			System.out.println(age);
		}
		
		System.out.println("*************************************");
		System.out.println(Arrays.toString(ages));
		
	}

}
