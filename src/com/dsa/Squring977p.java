package com.dsa;

import java.util.Arrays;

public class Squring977p {

	public static void main(String[] args) {

		int[] nums = { -4, -1, 0, 3, 10 };
		int[] result = new int[nums.length];
		int l = 0;
		int r = nums.length - 1;
		int index = nums.length - 1;

		while (l <= r) {
			int t1 = nums[l] * nums[l];
			int t2 = nums[r] * nums[r];
			if (t1 > t2) {
				result[index] = t1;
				l++;

			} else {
				result[index] = t2;
				r--;
			}
			index--;

		}

		System.out.println(Arrays.toString(result));

	}
}
