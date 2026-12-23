package com.oops;

class A{
	B b;

}
class B{
	
	String name="madhusudan";
	
}


public class ShollowCopy {

	public static void main(String[] args) {
		
		
		A a= new A();
		
		System.out.println(a.b.name);
		

	}

}
