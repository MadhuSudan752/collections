package com.oops;

public class Employee {

	public static void main(String[] args) {
		
		Encapsulation emp1=new Encapsulation();
		Encapsulation emp2=new Encapsulation();
		
		emp1.setEid(101);
		System.out.println(emp1.getEid());
		emp1.setEname("Madhusudan");
		emp2.setEname("Bandari");
		
		System.out.println(emp1.getEname());
		
		
		

	}

}
