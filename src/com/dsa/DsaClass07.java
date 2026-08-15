package com.dsa;

public class DsaClass07 {

	public static void main(String[] args) {
		int[][] arr = new int[3][4];
		
//		System.out.println(arr.length);//3
//		System.out.println(arr[2].length);//4
		arr[0][0]=8;
		arr[0][1]=21;
		arr[0][2]=7;
		arr[0][3]=13;
		
		arr[1][0]=7;
		arr[1][1]=19;
		arr[1][2]=3;
		arr[1][3]=13;
		
		arr[2][0]=7;
		arr[2][1]=12;
		arr[2][2]=16;
		arr[2][3]=4;

		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

}
