package com.dsa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSumProblem {

	public static void main(String[] args) {

		List<List<Integer>> li = new ArrayList<>();

		Integer[] arr = { -1, 0, 2, 0, -1, -1, 3, 2, 0, 1 };

		Arrays.sort(arr);

		// Opti

		for (int i = 0; i < arr.length - 2; i++) {
			int j = i + 1, k = arr.length - 1;
			while (j < k) {
				int sum = arr[i] + arr[j] + arr[k];
				if (sum == 0) {
					li.add(Arrays.asList(arr[i], arr[j], arr[k]));
					i++;j++;k--;
				} else if (sum > 0) {
					k--;
				} else {
					j++;
				}
			}
		}
		System.out.println(li);
		
		new ThreeSumProblem().show();

	}

	void show(){
		Integer[] arr = { -1, 0, 2, 0, -1, -1, 3, 2, 0, 1 };
		for(int i=0;i<arr.length-2;i++) {
		
		for(int j=i+1;j<arr.length-1;j++) {
			
			
			for(int k=j+1;k<arr.length;k++) {
				
				if(arr[i]+arr[j]+arr[k]==0) {
					System.out.println(i+" "+j+" "+k);
				}
			}
		}
	}
	
//	System.out.println(li);
	}

}
