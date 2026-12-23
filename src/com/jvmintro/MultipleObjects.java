package com.jvmintro;

public class MultipleObjects {

	int id;
	String name;
	double salary;
	String city;
	
	static String orgName="vcube";

	MultipleObjects() {

	}

	public MultipleObjects(int id, String name, double salary, String city) {

		this.id = id;
		this.name = name;
		this.salary = salary;
		this.city = city;
	}

	public static void main(String[] args) {
		
		String orgName="vss";
		
		System.out.println(orgName);
		 

		MultipleObjects madhu = new MultipleObjects();
		
		
		System.out.println(madhu.orgName);

		madhu.id = 101;
		madhu.name = "Madhusudan";
		madhu.salary = 10000000;
		madhu.city = "mncl";

		MultipleObjects sudan = new MultipleObjects();

		sudan.id = 102;
		sudan.name = "sudanmadhu";
		sudan.salary = 14000000;
		sudan.city = "chnr";

		MultipleObjects bms = new MultipleObjects();

		bms.id = 103;
		bms.name = "bmssudan";
		bms.salary = 5000000;
		bms.city = "angp";

		MultipleObjects[] arr = { madhu, sudan, bms };

		for (MultipleObjects obj : arr) {

			System.out.println(obj.id);
			System.out.println(obj.name);
			System.out.println(obj.salary);
			System.out.println(obj.city);
			obj.city = "madhu";
			System.out.println();

		}
		System.out.println("******************");

		for (MultipleObjects obj : arr) {

			System.out.println(obj.id);
			System.out.println(obj.name);
			System.out.println(obj.salary);
			System.out.println(obj.city);
			System.out.println();
		}

		System.out.println("******************");

		MultipleObjects m1 = new MultipleObjects(100, "laxmi", 400000, "manchi");

		MultipleObjects[] arr2 = { m1 };

		for (MultipleObjects obj : arr2) {
			System.out.println(obj.id);
			System.out.println(obj.name);
			System.out.println(obj.salary);
			System.out.println(obj.city);

		}
		
		

	}

}
