package com.dsa;

import java.util.Arrays;

public class Day01TwoPoiters {

	static boolean polindrome(String name) {
		boolean status = true;

		int left = 0;
		int right = name.length() - 1;

		while (left < right) {
			if (name.charAt(left) == name.charAt(right)) {
				left++;
				right--;
			} else {
				return false;
			}
		}

		return status;
	}

	public static void main(String[] args) {
//		String name = "ref";
//
//		boolean status = polindrome(name);
//
//		if (status)
//			System.out.println("Given name is polindrom");
//		else
//			System.out.println("Given name is not polidrom");
		
		
//		char[] s= {'e','r','k','k','u'};
//		
//        int left=0;
//        int right=s.length-1;
//
//        while(left<right){
//            char temp=s[left];
//            s[left]=s[right];
//            s[right]=temp;
//
//            left++;
//            right--;
//        }
//        
//        System.out.println(Arrays.toString(s));
        
        
        
        
        int[] arr1= {0,0,1,1,1,2,2,3,3,4};
        
        int left=0;
        int right=1;
        
        while(right<arr1.length) {
        	if(arr1[left]==arr1[right]) {
        		right++;
        	}
        	else {
        		left++;
        		arr1[left]=arr1[right];
        		right++;
        	}
        }
//		System.out.println(Arrays.toString(arr1));
        System.out.println(left);
        
        for(int i=0;i<=left;i++) {
        	System.out.print(arr1[i]+" ");
        }
		
		
		

	}

}
