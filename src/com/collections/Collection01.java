package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class Collection01 {

	public static void main(String[] args) {

		Collection<Integer> collection = new ArrayList<>();

		collection.add(5);
		collection.add(5);
		collection.add(4);
		collection.add(7);
		collection.add(7);
		collection.add(0);
		collection.add(6);

		System.out.println(collection);

		Collection<Integer> collection2 = new ArrayList<>();

		collection2.add(9);
		collection2.add(5);
		collection2.add(3);
		collection2.add(7);
		collection2.add(9);
		collection2.add(0);

		System.out.println(collection2);

		System.out.println(collection.equals(collection2));

		Collection<Integer> cl = new ArrayList<>();
		
		cl.addAll(collection);
		cl.addAll(collection2);
		
		System.out.println(cl);
		
		collection.remove(7);
		System.out.println("***********************************");
		System.out.println(collection);
		collection.remove(5);
		cl.remove(5);
		System.out.println(cl);
		
		System.out.println(cl.size());
		
//		for(int i=0;i<cl.size();i++) {
//			System.out.println();
//		}
		
	

	}

}
