package com.dsa;

import java.util.Arrays;

public class ReverseArray {

	public static void main(String[] args) {
		
		int[] arr= {7,4,9,1,0,4,2,7,4,6,9,1,3,2};
		int ln=arr.length-1;
		for (int i = 0; i <= ln/2 ; i++) {
			int temp = arr[i];
			arr[i] = arr[ln - i];
			arr[ln - i] = temp;
		}

		 System.out.println(Arrays.toString(arr));
	}

}
