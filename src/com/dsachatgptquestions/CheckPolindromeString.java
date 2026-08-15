package com.dsachatgptquestions;

public class CheckPolindromeString {
	static boolean isPolindrome(String name) {
		boolean status=true;
		
		int i=0;
		int j=name.length()-1;
		while(i<j) {
			if(name.charAt(i)!=name.charAt(j)) {
				return false;
			}
			i++;
			j--;
		}
		
		return status;
	}

	public static void main(String[] args) {
		String name="racecar";
		boolean status = isPolindrome(name);
		if (status) {
			System.out.println("Is polindrome String");
		} else
			System.out.println("Is  not polindrome String");

	}

}
