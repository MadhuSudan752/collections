package com.dsa;

import java.util.Arrays;

public class MedianOfTwoSortedArrays4p {

	public static void main(String[] args) {
		int[] array1 = { 1, 2, 3 };
		int[] array2 = { 6, 7, 8 };

		int[] array3 = new int[array1.length + array2.length];

		for (int i = 0; i < array1.length; i++) {
			array3[i] = array1[i];
			array3[array1.length + i] = array2[i];

		}
		int ln=array3.length/2;
		double square=(array3[ln-1]+array3[ln])/2;
				
		System.out.println(Arrays.toString(array3));
		System.out.println(square);
	}
}
