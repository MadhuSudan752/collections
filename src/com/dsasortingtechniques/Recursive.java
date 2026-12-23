package com.dsasortingtechniques;

public class Recursive {

	public static void main(String[] args) {
		recursive(5);
	}
	static void recursive(int n) {
		if(n==1)
			return;
		
		System.out.println(n);
		n=n-1;
		recursive(n);
	}

}
