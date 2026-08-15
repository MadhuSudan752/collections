package com.dsa;

public class DsaClass05 {


	static void minMaxOfNumbers() {
		int[] arr = { 11, 2, 3, 4, 5, 6, 74, 8, 9, 10 };
		int max = arr[0];
		int min = arr[0];

		for (int i = 1; i < arr.length; i++) {

			if (max < arr[i]) {
				max = arr[i];

			} else {
				if (min > arr[i])
					min = arr[i];
			}
		}

		System.out.println(max);
		System.out.println(min);
	}

	public static void main(String[] args) {
		
		DsaClass05.minMaxOfString();

	}

	static void minMaxOfString() {
		String[] names = new String[] { "Madhu", "Sudan", "Bandari", "Bms", 
				"Madhusudan","Bandari Madhusudan" };

		int maxs = names[0].length();
		String maxName = "";
		int mins = names[0].length();
		String minName = "";

		for (int i = 1; i < names.length; i++) {

			if (maxs < names[i].length()) {
				maxName = names[i];
			} else {
				if (mins > names[i].length()) {
					minName = names[i];
				}
			}
		}

		System.out.println(maxName);
		System.out.println(minName);
	}

}
