package com.dsa;

import java.util.Arrays;

public class StringWordReverse {

	public static void main(String[] args) {

		String sentence ="a good   example";

		String[] names = sentence.split(" ");

		int left = 0;
		int right = names.length - 1;

		while (left < right) {
			String temp = names[left];
			names[left] = names[right];
			names[right] = temp;
			left++;
			right--;
		}
		System.out.println(Arrays.toString(names));
		String name = "";

		for (int i = 0; i < names.length; i++) {

			if (names[i] != " ") {
				name = name + names[i];

				if (i != names.length - 1) {
					if (names[i + 1] != "") {
						name = name + " ";
					}
				}
			}
		}

		System.out.println(name);
		
		String[] str= {"madhu","sudan"," "," ","","bms"};
		
		System.out.println(str[4]);
		
		

	}

}
