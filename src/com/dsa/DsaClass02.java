package com.dsa;

public class DsaClass02 {

	public static void main(String[] args) {
		String[] names =new String[] {"Madhu","Sudan","Bandari","Bms","Madhusudan"};
		
		int[] array = {1,2,3,4,6,5,6,8,7,7,7,23};
		int sum=0;
		int avg=array.length;
		
		for (int i : array) {
			sum+=i;
		}
		System.out.println(sum);
		System.out.println(sum/avg);
	}

}
