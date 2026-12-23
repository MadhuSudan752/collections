package com.dsasortingtechniques;

import java.util.Arrays;

public class ArrayRotation {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		int k = 2;

		rotation(arr, k);

//		int[] arr1 = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
//
//		rotation(arr, k);

	}

	public static void rotation(int[] arr, int k) {

//		if (k > arr.length) {
//			k = k % 2;
//		}
		k = k % arr.length;
		if (k < 0) {
			k += arr.length;
		}

		int start = 0;
		int end = arr.length - 1;

//		reverse(arr, start, end);
//		reverse(arr, start, k - 1);
//		reverse(arr, k, end);
//		System.out.println("Right rotation array : " + Arrays.toString(arr));

		reverse(arr, start, k - 1);
		reverse(arr, k, end);
		reverse(arr, start, end);
		System.out.println("Left side rotation array : " + Arrays.toString(arr));

	}

	private static void reverse(int[] arr, int left, int right) {

		while (left < right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			left++;
			right--;
		}

	}

}
