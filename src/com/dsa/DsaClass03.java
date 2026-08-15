package com.dsa;

import java.util.Arrays;

public class DsaClass03 {

	public static void main(String[] args) {
		// Reverse an array

//		int[] array = { 1, 2, 3, 4 };
//
//		int[] array2 = array;

//		System.out.println(array2[0]);
//		System.out.println(array[1]);
//		System.out.println(array2[2]);
		
		DsaClass03.TwoPointers();
		
		
	}

	static void TwoPointers() {
		int[] arr = { 1, 2, 3, 4, 5,6};
		int temp=0;
		int left=0;
		int right=arr.length-1;
		
		while(left<right) {
			
			temp=arr[left];
			arr[left]=arr[right];
			arr[right]=temp;
			left++;
			right--;
			
		}
		System.out.println(Arrays.toString(arr));
	}
	
	static void characterTwoPoiter() {
//		int[] arr = { 1, 2, 3, 4, 5,6};
		
		char[] ch= {'A','B','C','D','E','F','G'};
		
		int temp=0;
		int left=0;
		int right=ch.length-1;
		
		while(left<right) {
			
			temp=ch[left];
			ch[left]=ch[right];
			ch[right]=(char)temp;
			left++;
			right--;
			
		}
		System.out.println(Arrays.toString(ch));
	}

}



















