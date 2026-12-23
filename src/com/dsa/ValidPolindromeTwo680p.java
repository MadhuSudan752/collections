package com.dsa;

public class ValidPolindromeTwo680p {

	public static void main(String[] args) {

		String s = "abca";
		int i = 0;

		while (i < s.length()) {

			String s1 = s.substring(0, i) + s.substring(i + 1);
			i++;
			String s2 = reverse(s1);
			if (check(s1, s2)) {
				System.out.println("True");
				break;
			} else {
				continue;
			}

		}

	}

	public static boolean check(String s1, String s2) {

		int i = 0;

		while (i < s1.length()) {

			if (s1.charAt(i) != s2.charAt(i)) {
				return false;
			}
			i++;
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

}
