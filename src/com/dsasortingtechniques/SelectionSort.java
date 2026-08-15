package com.dsasortingtechniques;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {
		
		int[] arr = { 6, 5, 8, 3, 2, 23, 7, 6, 9, 1 };
		int temp = 0;
		
		for(int i=0;i<arr.length;i++) {
			int minElement=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[minElement]>arr[j]) {
					
					minElement=j;
				}
			}
			temp=arr[minElement];
			arr[minElement]=arr[i];
			arr[i]=temp;
		}
		System.out.println(Arrays.toString(arr));
	}

}
