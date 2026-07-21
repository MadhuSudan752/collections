package com.arrays;

public class ForEach {
    public static void main(String[] args) {

        int[][] arr = {
                { 1, 2, 3, 4, 0 },
                { 9, 8, 7, 6, 5 },
                { 55, 3, 90, 1, 3, 0 },
                {  3, 66, 0, 1, 2, 3 } };
        // int[][] arr2= {
        //         { 1, 2, 3, 4, 0 },
        //         { 9, 8, 7, 6, 5 },
        //         { 55, 3, 90, 1, 3, 0 },
        //         { 33, 66, 0, 1, 2, 3 } };

        // int[][] newArr=new int[10][10];

        for(int[] arr3 :arr){
            for(int value : arr3){
                System.out.println(value);
              
            }
            
        }

    }
}
