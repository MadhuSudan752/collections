package com.javafndmtls;

public class Method01 {
	int a;
	int b;

	public static void main(String[] args) {
		System.out.println("main method started");
		Method01 m1 = new Method01();
//		m1.addition(12, 23);//calling method
		m1.addition();
		System.out.println("main method ended");

		m1.multiply((byte) 1, (short) 23, 100, 23l, 23.4f, 643.646);
		m1.devide(100, 5);
		m1.reminder(97, 7);
	}

	void multiply(byte b, short s, int i, long l, float f, double d) {
		System.out.println("static show method call");

		long d1 = (long) (b * s * i * l * f * d);
		System.out.println("multiply value  : " + d1);

	}

	void devide(float f, float f1) {

		float g = f / f1;
		System.out.println("devision : " + g);

	}
	
	void reminder(float f, float f1) {

		float g = f % f1;
		System.out.println("reminder : " + g);

	}

	void subtract(float a, double b) {
//		float minus = a-(float)b;
		double diff = a - b;
//		System.out.println("subtraction  : "+minus);
		System.out.println("subtraction  : " + diff);

	}

	void addition() {
		System.out.println("addition method without args");
		subtract(12, 2);
//		show();
	}

	void addition(int a, int b) {
		System.out.println("addition method with int args");
		this.a = a;
		this.b = b;
//		int sum = this.a + this.b;
		int sum = a + this.b;
		System.out.println("sum of two numbers : " + sum);
	}

}
