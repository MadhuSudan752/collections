package com.dsachatgptquestions;

import java.util.Arrays;

public class MergeTwoSortedArray {

	public static void merge(int[] nums1, int m, int[] nums2, int n) {

		int i = m - 1;
		int j = n - 1;
		int k = m + n - 1;

		while (j >= 0) {

			if (i >= 0 && nums1[i] > nums2[j]) {
				nums1[k] = nums1[i];
				i--;
			} else {
				nums1[k] = nums2[j];
				j--;
			}

			k--;
		}
	}

	public static void main(String[] args) {

//		int[] nums1
//		
//		MergeTwoSortedArray.merge();

		merge();

	}

	static void merge() {
		int[] arr1 = { 1, 3, 5, 7, 9 };
		int[] arr2 = { 2, 4, 6, 8 };

		int[] result = new int[arr1.length + arr2.length];

		int i = 0;
		int j = 0;

		int k = 0;

		while (i < arr1.length && j < arr2.length) {
			if (arr1[i] > arr2[j]) {
				result[k++] = arr2[j++];
			} else {
				result[k++] = arr1[i++];
			}

		}

		while (i < arr1.length) {
			result[k++] = arr1[i++];
		}
		while (j < arr2.length) {
			result[k++] = arr2[j++];
		}

		System.out.println(Arrays.toString(result));
	}
}
