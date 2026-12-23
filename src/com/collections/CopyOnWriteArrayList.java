package com.collections;

import java.util.ArrayList;
import java.util.Iterator;

public class CopyOnWriteArrayList {

	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<>();

		al.add(30);
		al.add(40);
		al.add(50);
		al.add(60);
		al.add(70);
		al.add(80);
		al.add(90);
		al.add(100);
		al.add(110);
		al.add(120);

//		for (Integer integer : al) {
//			System.out.println(integer);
//			al.add(53);
//		}

		Iterator<Integer> ite = al.iterator();

		while (ite.hasNext()) {
//			System.out.println(ite.next());

			int x = ite.next();
//			al.add(500);//fail fast

			if (x == 110) {
				ite.remove();
			}
		}
		
		System.out.println(al);

	}

}
