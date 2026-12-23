package com.dsavcube;

import java.util.Scanner;

public class BinarySearch {
	
	static int binarySearch(int[] arr, int target) {
		int low = 0;
		int high = arr.length - 1;

		while (low <= high) {

			int middle = low + (high - low) / 2;

			if (arr[middle] == target) {
				return middle;
			}
			if (arr[middle] < target) {
				low = middle + 1;
			}
			if (arr[middle] > target) {
				high = middle - 1;
			}
		}
		return -1;

	}

	public static void main(String[] args) {
		System.out.println("Main method started");

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a target value");
		int n=sc.nextInt();

		System.out.println("Index of target is : "+binarySearch(arr, n));

		System.out.println("Main method ended");

	}

}
