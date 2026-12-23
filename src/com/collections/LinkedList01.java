package com.collections;

import java.util.LinkedList;
import java.util.List;

public class LinkedList01 {

	public static void main(String[] args) {
		List<Integer> ll = new LinkedList<>();
		
		ll.add(43);
		ll.add(67);
		ll.add(12);
		ll.add(87);
		ll.add(34);
		ll.add(64);
		ll.add(92);
		ll.add(18);
		ll.add(85);
		ll.add(39);
		
//		System.out.println(ll.size());
		
//		System.out.println(ll);
		
		
		
		for (Integer integer : ll) {
			System.out.println(integer);
		}
	}

}
