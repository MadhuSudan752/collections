package com.arrays2;

import java.util.Arrays;

public class Arrays02 {

	public static void main(String[] args) {

		int[] arr = new int[] { 1, 2, 5, 3, 1, 10, 11, 12, 1 };
		reverseArray(arr);
//		System.out.println(Arrays.toString(arr));

//		for (int i = arr.length-1; i >=0; i--) {// print reverse an array
//			
//			System.out.println(arr[i]);
//			
//		}

		System.out.println(Integer.MAX_VALUE);// max size of array

//		int[] tempArray = new int[2147483647];//runtime error OutOfMemory

		// int[] array = new int[-10];//NegativeArraySizeException

		int[] be = {};
		System.out.println(be);

		int[] be1 = { 10, 12, 34, 64, 2, 98, 0, 5, 32 };
		System.out.println(be1.length);

	}

	static int[] reverseArray(int[] arr) {
		int ln = arr.length - 1;
		for (int i = 0; i <= ln / 2; i++) {
			int temp = arr[i];
			arr[i] = arr[ln - i];
			arr[ln - i] = temp;
		}

		 System.out.println(Arrays.toString(arr));
		return arr;
	}

}
