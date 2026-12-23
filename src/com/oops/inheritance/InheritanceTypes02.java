package com.oops.inheritance;

public class InheritanceTypes02 {

	public static void main(String[] args) {
		
		D d = new D(); 
	}

}
class B{
	B(){
		System.out.println("B constructor called");
	}
	
}
class C extends B{
	C(){
		System.out.println("C constructor called");
	}
	
}
class D extends C{
	D(){
		System.out.println("D constructor called");
	}
	
	
}
