package com.coll.camparableandcomparator;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Employees  {

	int id;
	String name;
	double salary;

	public Employees(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public int hashCode() {
//		return Objects.hash(id);
		return Integer.hashCode(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;

		if (obj == null || getClass() != obj.getClass())
			return false;

		Employees emp = (Employees) obj;

		return this.id == emp.id;
	}

	public static void main(String[] args) {

		Set<Employees> set = new HashSet<>();

		Employees emp1 = new Employees(12011, "Madhusudan", 100000);
		Employees emp2 = new Employees(12011, "Madhusudan", 70000);
		Employees emp3 = new Employees(12602, "Buddikana", 54000);
		Employees emp4 = new Employees(1034, "Bujjikana", 34000);
		Employees emp5 = new Employees(1205, "Baddikan", 42000);
		Employees emp6 = new Employees(13206, "Ambuja", 100000);
		Employees emp7 = new Employees(10332, "Diamsana", 150000);
		Employees emp8 = new Employees(1098, "Robochila", 20000);
		Employees emp9 = new Employees(16609, "Peddi", 200000);
		Employees emp10 = new Employees(15410, "Buchibabu", 50000);

		set.add(emp1);
		set.add(emp2);
		set.add(emp3);
		set.add(emp4);
		set.add(emp5);
		set.add(emp6);
		set.add(emp7);
		set.add(emp8);
		set.add(emp9);
		set.add(emp10);
		

		for (Employees employees : set) {
			System.out.print(employees);
			System.out.println();
		}
		System.out.println(set.size());

	}

	@Override
	public String toString() {
		return "id=" + id + ", name=" + name + ", salary=" + salary;
	}



}
