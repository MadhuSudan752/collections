package com.dsa;

import java.util.Arrays;

public class TargetSum {

	public static void main(String[] args) {

		int[] arr = {2, 1, 10, 11, 7, 8, 2, 9, 5, 3, 4};
		
		int left = 0, right = arr.length - 1;
		int target = 14;

		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] > arr[j]) {//sorting technique
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;

				}

			}

		}
		
		while(left<right) {
			int sum=arr[left]+arr[right];
			if(sum==target) {
				System.out.println(arr[left]+" "+arr[right]);
				left++;
				right--;
//				break;
			}else if(sum<target) {
				left++;
			}else if(sum>target) {
				right--;
			}
		}
		System.out.println(Arrays.toString(arr));

	}

}
