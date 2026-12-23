package com.dsaslidingwindow;

public class MaxConsecutiveOnes485p {

	public static void main(String[] args) {
		System.out.println("Main method started");

		int[] arr = { 1, 1,  0, 1, 1,1};

		int max = 0;
		for (int i = 0; i < arr.length; i++) {
			int len = 0;
			for (int j = i; j < arr.length; j++) {
				
				if (arr[j] == 0) {
					len = j - i;
					max = Math.max(max, len);
					break;
				}
			}
		}
		System.out.println(max);
		
		System.out.println("Main method inded");
	}

}
