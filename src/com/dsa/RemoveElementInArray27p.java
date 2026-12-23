package com.dsa;

import java.util.Arrays;

public class RemoveElementInArray27p {

	public static void main(String[] args) {
		int[] arr= {0,1,2,2,3,0,4,2};
		
		int val=2;
		
		int read=0;
		int write=0;
		while(read<arr.length) {
			if(arr[read]==val) {
				read++;
			}else {
				arr[write]=arr[read];
				write++;
				read++;
			}
		}
		
		System.out.println(write);
		System.out.println(Arrays.toString(arr));
		
		
	}

}
