package com.collections;

import java.util.ArrayList;
import java.util.List;

public class List021 {

	public static void main(String[] args) {
		List<Integer> l1 = new ArrayList<>();

		l1.add(54);
		l1.add(23);
		l1.add(43);
		l1.add(54);
		l1.add(75);
		l1.add(27);
		l1.add(97);
		l1.add(34);
		l1.add(52);
		l1.add(65);
		l1.add(54);

		System.out.println(l1);
		List<Integer> l2 = l1.subList(1, 3);
		System.out.println(l1.size());
		System.out.println(l2);

		l2.add(87);// add the values to l1 also
		l2.add(4);

		System.out.println(l1);
		System.out.println(l1.size());

		Integer[] it = l1.toArray(new Integer[0]);//Specific array 
		
		
		
		System.out.println(it);

	}

}
