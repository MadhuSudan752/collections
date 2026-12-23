package com.dsa;

public class ValidPolindromeTwo680p2 {

	public static boolean check(String s1, int l, int r) {

		char[] arr = s1.toCharArray();

		while (l < r) {
			if (arr[l] != arr[r]) {
				return false;
			}
			l++;
			r--;

		}
		return true;

	}

	public static String reverse(String s) {

		char[] arr = s.toCharArray();
		int left = 0;
		int right = arr.length - 1;
		while (left < right) {
			char temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			left++;
			right--;

		}
		return new String(arr);

	}

	public static void main(String[] args) {
		
		
		String s="afgfea";
		int i=0;

		while (i < s.length()) {

//			String s1 = s.substring(0, i) + s.substring(i + 1);
			
			i++;

		}

	}

}
