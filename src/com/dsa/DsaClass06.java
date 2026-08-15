package com.dsa;

public class DsaClass06 {

	static boolean isPrime(int n) {
		boolean status = true;

		if (n == 0 || n == 1) {
			return false;
		}

		for (int i = 2; i < n; i++) {
			if (n % i == 0) {
				status = false;
			}
		}

		return status;
	}

	public static void main(String[] args) {

		int[] arr = { 23, 43, 1, 2, 3, 53, 65, 7, 33, 91, 97, 5, 43 };

		for (int i = 0; i < arr.length; i++) {
			boolean status = isPrime(arr[i]);

			if (status) {
				System.out.println(arr[i]);
			}
		}

	}

}
