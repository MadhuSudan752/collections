package com.dsasortingtechniques;

import java.util.Arrays;

public class MergeSort {

	public static void main(String[] args) {

		int[] arr = { 8, 7, 6, 5, 4 };

		MergeSort.devide(arr);

	}

	static void devide(int[] arr) {

		if (arr.length == 1)
			return;

		int[] leftArray = new int[arr.length / 2];
		int[] rightArray = new int[arr.length - leftArray.length];

		for (int i = 0; i < leftArray.length; i++) {
			leftArray[i] = arr[i];
		}
		for (int j = 0; j < rightArray.length; j++) {

			rightArray[j] = arr[leftArray.length + j];
//			rightArray[j]=arr[i++]; // initilize i in top of above for loop 
		}

		devide(leftArray);
		System.out.println(Arrays.toString(leftArray));

		devide(rightArray);
		System.out.println(Arrays.toString(rightArray));

	}

}
