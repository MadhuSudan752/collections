package com.javafndmtls;

public class Constructors011 {

	public static void main(String[] args) {

		Constructors011 c11 = new Constructors011();
		Constructors011 c12 = new Constructors011();
		System.out.println(c11);
		Constructors011 c13 = c11.show(c12);
		System.out.println(c13);

	}
	
	Constructors011 show(Constructors011 obj) {
		return this;// return c11 object
		// return this;//return c12 object
		
	}

}
