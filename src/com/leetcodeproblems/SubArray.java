package com.leetcodeproblems;

public class SubArray {
    public static void main(String[] args) {

        int[] array = { 2, 3, 1, 4, 5, 3, 5, 1 };
        int SubArray = 3;
        int target = 9;
        
        for (int i = 0; i <= array.length-SubArray; i++) {
            int sum=0;
            for(int j=0;j<SubArray;j++){
                sum+=array[i+j];
            }
            if(sum==target){
                System.out.println("hello "+ i);
            }

        
        }

    }

}
