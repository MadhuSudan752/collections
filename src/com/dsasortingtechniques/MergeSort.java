package com.dsasortingtechniques;

import java.util.Arrays;

public class MergeSort {

	public static void main(String[] args) {

		int[] arr = { 8, 7, 6, 5, 4 };

		MergeSort.devide(arr);
		System.out.println(Arrays.toString(arr));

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
		System.out.println("Left side array : " + Arrays.toString(leftArray));

		devide(rightArray);
		System.out.println("Right side array" + Arrays.toString(rightArray));

		merge(arr, leftArray, rightArray);

	}

	static void merge(int[] arr, int[] leftArray, int[] rightArray) {

		int i = 0, j = 0, k = 0;

		while (i < leftArray.length && j < rightArray.length) {
			
			if (leftArray[i] > rightArray[j]) {
				arr[k++] = rightArray[j++];
			} else
				arr[k++] = leftArray[i++];
		}

		while (i < leftArray.length) {
			arr[k++] = leftArray[i++];
		}
		while (j < rightArray.length) {
			arr[k++] = rightArray[i++];
		}

	}

}
