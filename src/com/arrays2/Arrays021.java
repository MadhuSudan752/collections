package com.arrays2;

public class Arrays021 {

	int[] arr = new int[] { 76, 37, 89, 76, 98, 12 };

	static void avgOfArray(int[] arr) {
		int ln = arr.length;

		int sum = 0;

		for (int i : arr) {
			sum += i;
		}
		System.out.println("The sum of given array : " + sum);
		System.out.println("The avg of given array : " + sum / ln);
	}

	public void maxElement(int[] arr) {
		int max = arr[0];
		int min = arr[0];

		for (int i : arr) {
			if (min > i) {// (>(minumum) <(maximum))
				min = i;
			}else {
				if (max < i) {
					max = i;
				}
			}

		}
//		for (int i : arr) {//this is also a valid
//			if (max < i) {
//				max = i;
//			}
//		}
		System.out.println("The min element in given array is : " + min);
		System.out.println("The max element in given array is : " + max);
	}

	public static void main(String[] args) {

		Arrays021 a21 = new Arrays021();

//		avgOfArray(a21.arr);

//		a21.maxElement(a21.arr);
//		double d = 12.3456;
//
//		System.out.printf("%.2f", d);
		
		
		a21.maxElement(a21.arr);

	}

}
