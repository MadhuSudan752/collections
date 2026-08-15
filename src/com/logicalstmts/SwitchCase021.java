package com.logicalstmts;


public class SwitchCase021 {

	public static void main(String[] args) {

		String grade = "B";
		String gradeStatus = switch (grade) {
		case "A" -> {
			yield "super";
		}
		case "B" -> {
			yield "chuper";
		}
		default -> {
			yield "failed";
		}
		};
		System.out.println(gradeStatus);

		String fruit = "apple";

		int price = switch (fruit) {
		case "apple": {
			yield 123;
		}
		case "mango": {
			yield 100;
		}
		default:
			yield 0;

		};
		System.out.println(price);
		
		System.out.println(new SwitchCase021().show("mango"));

	}

	int show(String fruit) {
		String fruite = fruit;
		switch (fruite) {
		case "apple": {
			return 123;
		}
		case "mango": {
			return 100;
		}
		default:
			return 0;

		}
	}

}
