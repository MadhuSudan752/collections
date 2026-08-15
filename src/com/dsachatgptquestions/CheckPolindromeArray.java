package com.dsachatgptquestions;

public class CheckPolindromeArray {
	static boolean isPolindrome(int[] arr) {
		boolean status = true;

		int i = 0;
		int j = arr.length - 1;

		while (i < j) {

			if (arr[i] != arr[j]) {
				return false;
			}
			i++;
			j--;
		}

		return status;

	}

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 3, 2, 1 };
		boolean status = isPolindrome(arr);
		if (status) {
			System.out.println("Is polindrome array");
		} else
			System.out.println("Is  not polindrome array");
	}

}
