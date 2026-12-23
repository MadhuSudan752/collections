package com.vcubetasksatlab;

import java.util.Arrays;

public class TransportArray {

	public static void main(String[] args) {
		int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

		int[][] arr2 = new int[arr.length][arr[0].length];

//		for (int i = 0; i < arr.length; i++) {
//			for (int j = 0; j < arr[i].length; j++) {
//				arr2[j][i] = arr[i][j];
//			}
//		}
		
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 2; j>=0; j--) {
				
				arr2[i][j] = arr[j][i];
			}
		}
		
		
		
		
		for (int[] is : arr2) {
			for( int is2 : is) {
				System.out.print(is2+" ");
			}
			System.out.println();
		}
	}

}
