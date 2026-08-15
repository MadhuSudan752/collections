package com.logicalstmts;

import java.util.ArrayList;
import java.util.List;

public class ForLoop01 {
// for loop why 
	// whenever you represent the stts and logics repeatedly
	public static void main(String[] args) {
		
		int number=10;
		for(int i=1;i<=number;i++) {
			System.out.println(i);
		}
		System.out.println("----------------------------------------------");
		int num=1;
		for(int i=100 ;i>=num;i--) {
			System.out.print(i+" ");
		}
		
		System.out.println("-----------------------------------------");
		
		int[] array = new int[] {1,2,3,4,5,6,7};
		
		for (int i : array) {
			
			System.out.println(i);
			
		}
		System.out.println("------------------------------------------");
		
		List<Integer> list = new ArrayList<>();
		list.add(12);
		list.add(12);
		list.add(12);
		list.add(12);
		
		System.out.println(list);
	}

}
