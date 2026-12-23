package com.dsa;

import java.util.Arrays;

public class RemoveDuplicateElementsInArray80p {

	public static void main(String[] args) {
		int[] arr = { 1, 1, 1, 2, 2, 3 };
//		int[] arr = { 0,0,1,1,1,1,2,3,3};
		int left = 0;
		int right = 1;
		boolean status = true;

		while (right < arr.length) {
			if(arr[left]==arr[right]) {
//				left++;
//				arr[left]=arr[right];
				right++;
				
			}else if(arr[left]!=arr[right]) {
				left++;
				arr[left]=arr[right];
				right++;
			}
//			else {
//				right++;
//			}

			
		}
		
		System.out.println(Arrays.toString(arr));
		System.out.println(left);

//		int[] arr= {1,1,1,1,2,2,3};
//		int r=1;
//		int l=0;
//		while(r<arr.length) {
//			if(arr[l]==arr[r] ) {
//				r++;
//			}else {
//				l=l+1;
//				arr[l]=arr[r];
//				r++;
//			}
//		}
//		System.out.println(Arrays.toString(arr));
	}

}
