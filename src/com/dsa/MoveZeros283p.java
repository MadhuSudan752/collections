package com.dsa;

import java.util.Arrays;

public class MoveZeros283p {

	public static void main(String[] args) {
		int[] arr = { 0, 1, 0, 6, 0, 4, 0,0,0,0,0,3, 0, 3, 12 };
		int write = 0;
		int read = 0;
		int count=0;

		while (read < arr.length) {
			if (arr[read] == 0) {
				read++;
			} else {
				arr[write] = arr[read];
				arr[read] = 0;
				count++;
				write++;
				read++;
			}
		}
		System.out.println(write-1);
		System.out.println(Arrays.toString(arr));
		
	}

}
