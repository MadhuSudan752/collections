package com.oops.methodoverridingrules;


public class ChildClass1 extends ParentClass {
	
	 public void show() {
		System.out.println("Child 1 show methos called");
	}
	 
	 int num() {//primitive same
		 System.out.println("Child 1 num Methid called");
		 return 20;
	 }
	 
	 Double numberMethod() {//co-varient 
		 //return type same or its sub types
		 System.out.println("Child 1 number method called");
		 return 10.0;
	 }

	public static void main(String[] args) {
		ChildClass1 ch1=new ChildClass1();
		
		ch1.show();
		ch1.print();
		
		ch1.num();
		
		ch1.numberMethod();
		
//		ChildClass1 obj=ch1.objectMethod(new Object());
		
		ch1.privateMethod();
		
		
		ch1.staticMethod();

	}
	
	
	Object objectMethod(Object obj) {
		System.out.println("Child 1 object method called");
		
//		return new Object();
		
//		return new ChildClass2();
		
//		ChildClass1  obj2 = (ChildClass1) obj;//Down-casting
		
		return obj;
		
	}
//	@Override
	private void privateMethod() {//without override anotation is possible
		//but consider different methods
		System.out.println("Child private method called");
	}
	
//	@Override
	 static void staticMethod() {
		 System.out.println("child static method");
	 }
	

}
