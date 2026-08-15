package com.logicalstmts;

public class ForLoop021 {

	public static void main(String[] args) {

//		for (int i = 2; i <= 30; i++) {
//			if (i % 2 == 0) {
//				System.out.println(i);
//				System.out.println();
//			}
//			else {
//				System.out.println(i);
//				System.out.println();
//			}
//		}
//		System.out.println("-----------------------------------");
//
//		for (int i = 100; i != 0; i--) {
//			if (i % 2 == 0) {
//				System.out.println(i);
//			}
//		}
		
		
		for(int i=1;;i++) {
			if(i==3) {
				break;
			}
			System.out.println(i);
		}
		
		
		{ //method inside the block is possible
			int a=10;
			System.out.println(a);
		}
	}

}
