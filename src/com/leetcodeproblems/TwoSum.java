package com.leetcodeproblems;

public class TwoSum {
    public static void main(String[] args) {
        int[] array = new int[]{1,4,3,5};
        int [] arr = {12,3,4,4,5};
        int[][] ar ={
            {1,2},
            {1,2}
        };
        int target=9;

        for(int i=0;i<array.length;i++){
            for(int j=i+1;j<array.length;j++){

                if(array[i]+array[j]==target){
                    System.out.println(i+" "+j);
                   
                  
                }
               
            }
        }
        
    }

}
