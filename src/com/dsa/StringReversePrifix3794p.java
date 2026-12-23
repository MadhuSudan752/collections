package com.dsa;

public class StringReversePrifix3794p {

	public static void main(String[] args) {
		String name="abcd";
//		System.out.println(name.substring(2));
		
		String name1="";
		int val=2;
		
		int i=0;
		while(i<val) {
			name1=name.charAt(i)+name1;
			name1=name1+name.charAt(i+val);
			i++;
		}
		System.out.println(name1);
	}

}
