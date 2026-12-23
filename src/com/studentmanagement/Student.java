package com.studentmanagement;

import java.util.ArrayList;

public class Student {
	String sName;
	int age;
	long roll;

	public Student(String sName, int age, long roll) {
		super();
		this.sName = sName;
		this.age = age;
		this.roll = roll;
	}

	public static void main(String[] args) {
		ArrayList<Student> al = new ArrayList<Student>();

		al.add(new Student("Madhu", 23, 505));
		al.add(new Student("Madhu", 23, 505));
		al.add(new Student("Madhu", 23, 505));
		al.add(new Student("Madhu", 23, 505));

		print(al);

	}

	public static void print(ArrayList<Student> al) {
		for (Student st : al) {

			System.out.print(st.sName+" ");
			System.out.print(st.age+" ");
			System.out.print(st.roll+" ");
			System.out.println();

		}
	}

}
