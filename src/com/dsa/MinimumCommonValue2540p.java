package com.dsa;

public class MinimumCommonValue2540p {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 6 };

		int[] arr1 = { 2, 3, 4, 5 };

		int temp = arr1[arr1.length - 1];
		int left = 0;
		int right = 0;

		while (left < arr.length && right < arr1.length) {

			if (arr[left] == arr1[right]) {

				temp = arr[left];
				break;
			}

			if (arr[left] < arr1[right]) {
				left++;
			} else {
				right++;
			}

		}
		System.out.println(temp);
	}
}
