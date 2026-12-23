package com.dsa;

import java.util.Arrays;

public class RemoveDuplicateElementsInArray {

	public static void main(String[] args) {
		int[] arr= {1,2,2,3,3,4,5};
		int r=1;
		int l=0;
		while(r<arr.length) {
			if(arr[l]==arr[r] ) {
				r++;
			}else {
				l++;
				arr[l]=arr[r];
				r++;
			}
		}
		System.out.println(Arrays.toString(arr));
	}

}
