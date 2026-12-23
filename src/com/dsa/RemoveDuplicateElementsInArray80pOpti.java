package com.dsa;

import java.util.Arrays;

public class RemoveDuplicateElementsInArray80pOpti {

	public static void main(String[] args) {
		int[] nums = { 0, 0, 1, 1, 1, 1, 2, 3, 3 };

		int left = 2;
		int right = 2;

		while (right < nums.length) {
			if (nums[right] != nums[left - 2]) {
				nums[left] = nums[right];
				left++;
			}
			right++;
		}
		System.out.println(Arrays.toString(nums));
		System.out.println(left);
	}

}
