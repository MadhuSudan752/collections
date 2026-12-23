package com.dsaslidingwindow;

public class MaximusSubArraySizeK {

	public static void main(String[] args) {
		
		int[] arr= {1,3,6,3,5,7,8,3,2,5,6,2,30};
		int k=4;
		
		int window=0;
		for(int i=0;i<k;i++) {
			
			window+=arr[i];

		}
		int max=window;
		
		for(int j=k;j<arr.length;j++) {
			window+=arr[j];
			window-=arr[j-k];
			
			max=Math.max(max, window);
		}
		System.out.println(max);
	}

}
