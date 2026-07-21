package com.leetcodeproblems;

public class PriamryDaigonal {
    public static void main(String[] args) {

        int[][] array = new int[][] {
                { 6, 2, 8 },
                { 3, 1, 2 },
                { 4, 2, 3 }

        };
        int sum=0;
        
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if(i+j==array.length-1){
                    sum+=array[i][j];
                }

            
            }
        }
        System.out.println(sum);

    }

}
