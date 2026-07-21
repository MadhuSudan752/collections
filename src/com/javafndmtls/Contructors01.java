package com.javafndmtls;

public class Contructors01 extends Madhu {
	int age;
	int id;

	public static void main(String[] args) {

		Contructors01 madhu = new Contructors01();
		madhu.print();
		madhu.age = 22;
		madhu.id=101;
		Contructors01 cn1 = madhu.show(madhu);
		System.out.println("madhu object address"+madhu);
		System.out.println("***********************************");
		System.out.println(cn1.age);
		System.out.println(cn1.id);
		System.out.println("*********************************");
		Contructors01 obj2=madhu;
		obj2.age=10;
		obj2.id=2111;
		System.out.println(obj2.age);
		System.out.println(obj2.id);
		System.out.println("********************************");
		System.out.println(madhu.age);
		System.out.println(madhu.id);
		
		 Contructors01 obj4=cn1;
		 System.out.println(obj4.age);
		 System.out.println(obj4.id);
	}

	Contructors01 show(Contructors01 obj) {
		System.out.println("in method "+obj.age);
		System.out.println("in method "+obj.id);
		obj.age=19;
		obj.id=102;
		return new Contructors01();//ikkada new object ni pampisthunnav
	}

//	void print() {
//		System.out.println("local print method called");
//	}

}

class Madhu {
	final void print() {
		System.out.println("final method called");
	}
}