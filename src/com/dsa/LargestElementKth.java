package com.dsa;

public class LargestElementKth {

	public static void main(String[] args) {
		int[] arr = new int[] { 2, 55, 6, 3, 48, 7, 6, 1, 9, 2, 10 };
		int k = 3;
		int large = Integer.MAX_VALUE;

		for (int i = 0; i < k; i++) {
			int max = arr[0];

			for (int j = 0; j < arr.length; j++) {

				if (max < arr[j] && large > arr[j]) {

					max = arr[j];
				}

			}
			large = max;

		}

		System.out.println(large);

//		for(int i=0;i<arr.length;i++) {
//			if(arr[i]>max) {
//				max=arr[i];
//			}
//		}
//		System.out.println(max);

	}

}
