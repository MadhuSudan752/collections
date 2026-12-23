package com.dsa;

public class LongestPolidromicSubString5p {

	public static void main(String[] args) {
		String s = "babadabba";

		String result = "";

		for (int i = 0; i < s.length(); i++) {
			for (int j = i; j < s.length(); j++) {
				if (isPoli(s, i, j) == true) {
					if (j - i + 1 > result.length()) {
						result = s.substring(i, j + 1);
					}
				}
			}
		}
		System.out.println(result);

	}

	private static boolean isPoli(String s, int i, int j) {

		while (i < j) {
			if (s.charAt(i) != s.charAt(j)) {
				return false;
			}
			i++;
			j--;
		}

		return true;
	}

}
