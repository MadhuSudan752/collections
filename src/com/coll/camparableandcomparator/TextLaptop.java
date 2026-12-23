package com.coll.camparableandcomparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TextLaptop {

	public static void main(String[] args) {
		
		Laptop l = new Laptop("Pavilion", "Hp", 72000);
		Laptop l2 = new Laptop("ThinkPad", "Lenovo", 62000);
		Laptop l3 = new Laptop("Macbook", "Apple", 172000);
		Laptop l4 = new Laptop("Notebook", "Acer", 52000);
		Laptop l5 = new Laptop("Bmsbrand", "Bandari", 220000);
		Laptop l6 = new Laptop("Vivobook", "Asus", 70000);

		
		List<Laptop> list = new ArrayList<>();
		
		list.add(l);
		list.add(l2);
		list.add(l3);
		list.add(l4);
		list.add(l5);
		list.add(l6);
		
		Collections.sort(list);
		
		for (Laptop laptop : list) {
			System.out.println(laptop);
		}

	}

}
