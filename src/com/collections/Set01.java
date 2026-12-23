package com.collections;

import java.util.HashSet;
import java.util.Set;

public class Set01 {

	public static void main(String[] args) {
		Set<Integer> set = new HashSet<>();
		
		set.add(12);
		set.add(15);
		set.add(11);
		set.add(16);
		set.add(26);
		set.add(46);
		set.add(16);
		set.add(36);
		set.add(65);
		set.add(34);
		
		System.out.println(set);
		
		System.out.println("*********************************");

		Set<String> set1 = new HashSet<>();
		
		set1.add("Madhu");
		set1.add("SudanMadhu");
		set1.add("BujjiBndari");
		set1.add("Bajji");
		set1.add("Laddu");
		set1.add("Buddi");
		
		
		for (String string : set1) {
			
			System.out.print(" "+string+" : "+string.hashCode()%16);
		}
		System.out.println();
		System.out.println(set1);
		
		
		
		
		
	}

}
