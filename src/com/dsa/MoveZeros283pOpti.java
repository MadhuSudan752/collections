package com.dsa;

import java.util.Arrays;

public class MoveZeros283pOpti {

	public static void main(String[] args) {
//		int[] arr = { 0, 1, 0, 6, 0, 4, 3, 0, 3, 12 };
		
		int[] arr = { 1,0,2,0,3,1,4 };
		int left = 0;
		int right = 0;
		int temp = 0;

		while (right < arr.length) {
			if (arr[right] == 0) {
				right++;
			} else {
				temp = arr[left];
				arr[left] = arr[right];
				arr[right] = temp;
				left++;
				right++;
			}
		}

		System.out.println(Arrays.toString(arr));
		System.out.println(left-1);
	}

}
