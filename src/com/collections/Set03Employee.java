package com.collections;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Set03Employee {
	int id;
	String name;

	Set03Employee(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public static void main(String[] args) {

		Set03Employee e1 = new Set03Employee(101, "Madhu");
		Set03Employee e2 = new Set03Employee(101, "Madhu");

		
		String s1=null;
		String s2=null;
//		System.out.println(s1.equals(s2));
		
//		System.out.println(Objects.equals(s1,s2));
		

		Set03Employee e3 = e1;

		Set<Set03Employee> s = new HashSet<>();

		s.add(e2);
		s.add(e1);
		s.add(e3);

		System.out.println(s);
		System.out.println(s.size());
		System.out.println(e1.equals(e2));
		System.out.println(e1.equals(e3));
		System.out.println();
		System.out.println(e1 instanceof Set03Employee);
		System.out.println(e2 instanceof Set03Employee);
		System.out.println(e3 instanceof Set03Employee);

	}

	@Override
	public String toString() {
		return "Set03Employee id=" + id + ", name=" + name;
	}
}
