package com.dsa;

public class SearchInsertPosition35p {

	public static void main(String[] args) {

		System.out.println(show());
		
	}
	
	static int show() {
		int[] arr= {1,3,5,6};
		int target=5;
		
		int i=0;
		int j=0;
		int value=0;
		
		if(arr[arr.length-1]<target) {
//			System.out.println(arr.length);
			return arr.length;
		}
		
		while(j<arr.length) {
			if(arr[j]>=target) {
				value=i;
				break;
			}else {
				i++;
				j++;
			}
		}
		return value;
	}

}
