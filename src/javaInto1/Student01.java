package javaInto1;

public class Student01 {

	public static void main(String[] args) {
		int rollNumber = 101;
		String name = "sasu";
		int age = 24;
		char genedr = 'M';
		String section = "B section";
		int[] marks = { 70, 90, 85, 84, 90 };

		boolean passedStatus = false;
		char grade = 'C';

		double sum = 0;

		for (int i = 0; i < marks.length; i++) {

			sum = sum + marks[i];
		}

		double percentage = sum / 500 * 100;
		

		if (percentage > 60) {

			grade = 'A';
			passedStatus = true;

		}
		System.out.println("student name :"+name);
		System.out.println("passed status :"+passedStatus);
		System.out.println("total obtained marks :" + sum);
		System.out.println(percentage);

	}

}
