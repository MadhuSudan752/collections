package com.arrays2;

import java.util.Arrays;
import java.util.Scanner;

public class Arrays03 {

	static void mergeOftwoArrays() {
		int[] array1 = { 1, 2, 3, 4, 5 };
		int[] array2 = { 6, 7, 8, 9, 10 };
		int[] array3 = new int[array1.length + array2.length];

		for (int i = 0; i < array1.length; i++) {
			array3[i] = array1[i];
		}
		for (int i = 0; i < array2.length; i++) {
			array3[array1.length + i] = array2[i];
		}
		System.out.println(Arrays.toString(array3));

	}

	public void readEleFromConsole() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array length");
		int length = sc.nextInt();
		int[] array = new int[length];
		System.out.println("Enter the elements in below ");
		for (int i = 0; i < array.length; i++) {
			array[i] = sc.nextInt();
		}

		System.out.println(Arrays.toString(array));
		
		
	}

	static void findPrimeNumbers(int[] arr) {

		for (int i : arr) {
			boolean status=false;
			if (i == 1) {
				continue;
			}
			for (int j = 2; j < i; j++) {
				if (i % 2 == 0) {
					status=true;
				}
			}
			if (!status) {
				System.out.println("This is prime number of an array :" + i);
			}

		}

	}

	public static void main(String[] args) {

		int[][] array = new int[3][5];

		int[] array2 = { 23, 54, 1, 23, 5, 71, 4, 3, 44, 66, 86, 3, 23, 5 };
		// Arrays03.findPrimeNumbers(array2);

//		System.out.println(array.length);
//		System.out.println(array[0].length);
		int[] arr= {23,43,1,2,3,53,65,7,33,91,97,5,43};

		Arrays03.findPrimeNumbers(arr);

	}

	static void findDuplicateElement() {

		int[] array = { 1, 2, 3, 1, 4, 2, 5, 6, 1 };

		for (int i = 0; i < array.length; i++) {
			int cmp = 0;
			for (int j = i + 1; j < array.length; j++) {
				if (array[i] == array[j]) {

					System.out.println("This the duplicate element : " + array[j]);

				}

			}
		}

	}

}
