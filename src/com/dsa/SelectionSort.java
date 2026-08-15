package com.dsa;

import java.util.Arrays;

public class SelectionSort {
	static void withOutMinIndex() {

		int[] arr = { 7, 3, 6, 9, 12, 7, 4, 7, 2, 4, 1 };
		int count = 0;
		int temp = 0;
		int count1 = 0;

		for (int i = 0; i < arr.length; i++) {
			count++;
			for (int j = i + 1; j < arr.length; j++) {
				count1++;
				if (arr[i] > arr[j]) {

					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(count);
		System.out.println(count1);

	}

	public static void main(String[] args) {

		SelectionSort.withOutMinIndex();
		int[] arr = { 7, 3, 6, 9, 12, 7, 4, 7, 2, 4, 1 };
		int count = 0;
		int temp = 0;
		int count1 = 0;

		for (int i = 0; i < arr.length; i++) {
			count++;
			int minIndex = i;
			for (int j = i + 1; j < arr.length; j++) {
				count1++;
				if (arr[j] < arr[minIndex]) {
					minIndex = j;
				}
			}
			temp = arr[i];
			arr[i] = arr[minIndex];
			arr[minIndex] = temp;
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(count);
		System.out.println(count1);
	}

}
