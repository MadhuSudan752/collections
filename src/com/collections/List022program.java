package com.collections;

import java.util.ArrayList;
import java.util.List;

public class List022program {
	
	int eid;
	String ename;
	double salary;

	public List022program(int eid, String ename, double salary) {
		this.eid = eid;
		this.ename = ename;
		this.salary = salary;
	}
	
	@Override
	public String toString() {

		return "Employee info :  >>> Employee name : "+ename+ 
				", Employee id : "+eid+
				", Employee salary : "+salary;
	}

	public static void main(String[] args) {
		
		List022program e1 = new List022program(18, "madhu", 100000);
		List022program e2 = new List022program(13, "sudan", 200000);
		List022program e3 = new List022program(19, "bandari", 600000);
		List022program e4 = new List022program(11, "bms", 400000);
		List022program e5 = new List022program(17, "madhusudan", 100000);
		
		System.out.println(e1);

		List<List022program> empList = new ArrayList<>();

		empList.add(e1);
		empList.add(e2);
		empList.add(e3);
		empList.add(e4);
		empList.add(e5);

//		System.out.println(empList);
		
		
		
		for (List022program emp : empList) {
			
//			System.out.println(list022program.eid);
//			System.out.println(list022program.ename);
//			System.out.println(list022program.salary);
			
			
			System.out.println(emp);
			
		}

	}

}
