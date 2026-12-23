package com.oops.inheritance;

public class ShallowCopy {
	int id;
	String name;
	String city;

	public ShallowCopy(int id, String name, String city) {
		this.id = id;
		this.name = name;
		this.city = city;
	}

	public ShallowCopy(ShallowCopy sc) {
		this.id = sc.id;
		this.name = sc.name;
		this.city = sc.city;

	}

	public static void main(String[] args) {

		ShallowCopy sc = new ShallowCopy(101, "Madhusudan", "mncl");

		System.out.println(sc.id + " " + sc.name + " " + sc.city);

//		ShallowCopy sc1=sc;
//		
//		sc1.id=111;

		ShallowCopy sc1 = new ShallowCopy(sc);
		sc1.id = 111;
		sc1.name = "madhu";
		sc1.city = "hyd";
		System.out.println(sc1.id + " " + sc1.name + " " + sc1.city);
		
		
		System.out.println(sc.equals(sc1));

	}
}