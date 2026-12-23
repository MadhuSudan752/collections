package com.coll.camparableandcomparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Employees2  implements Comparable<Employees2>{

	int id;
	String name;
	double salary;

	public Employees2(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public static void main(String[] args) {

		List<Employees2> list = new ArrayList<>();

		Employees2 emp1 = new Employees2(12011, "Madhusudan", 100000);
		Employees2 emp2 = new Employees2(12011, "Madhusudan", 70000);
		Employees2 emp3 = new Employees2(12602, "Buddikana", 54000);
		Employees2 emp4 = new Employees2(1034, "Bujjikana", 34000);
		Employees2 emp5 = new Employees2(1205, "Baddikan", 42000);
		Employees2 emp6 = new Employees2(13206, "Ambuja", 100000);
		Employees2 emp7 = new Employees2(10332, "Diamsana", 150000);
		Employees2 emp8 = new Employees2(1098, "Robochila", 20000);
		Employees2 emp9 = new Employees2(16609, "Peddi", 200000);
		Employees2 emp10 = new Employees2(15410, "Buchibabu", 50000);

		list.add(emp1);
		list.add(emp2);
		list.add(emp3);
		list.add(emp4);
		list.add(emp5);
		list.add(emp6);
		list.add(emp7);
		list.add(emp8);
		list.add(emp9);
		list.add(emp10);
		
		Collections.sort(list);

		for (Employees2 employees2 : list) {
			System.out.println(employees2);
//			System.out.println();
		}

	}

	@Override
	public String toString() {
		return "Employees2 [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}

	@Override
	public int compareTo(Employees2 o) {
		if(this.salary>o.salary) return 1;
		else if(this.salary<o.salary) return -1;
		else return 0;
	}

}
