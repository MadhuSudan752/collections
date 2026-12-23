package com.dsavcube;

import java.util.Scanner;


public class LinearSearch {

	public static void main(String[] args) {
		int[] rollNumbers = { 2, 5, 21, 7, 6, 13, 9, 11 };

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a key ");
		int key = sc.nextInt();

		System.out.println("Key index is : "+search(rollNumbers, key));

	}

	static int search(int[] arr, int key) {
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == key) {
				return i;
			}
		}
		return -1;
	}

}
 