package com.stringhandling;

public class TextstrDemo1 {

	public static void main(String[] args) {
		String s1 = new String();
		System.out.println(s1);
		
		String str="madhu";
		String str1="";
//		for(int i=0;i<str.length();i++) {
//			str1=str.charAt(i)+str1;
//		}
		
		char[] c = str.toCharArray();
		for (char d : c) {
			str1=d+str1;
		}
		System.out.println(str1);
		
		String s2="mAdhu";
		String s3="mAdhuqsudanq";
		System.out.println(s3.compareTo(s2));

	}

}
