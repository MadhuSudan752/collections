package com.leetcodeproblems;

public class MaxElement {
    public static void main(String[] args) {
        int[] nums ={2,2,1,1,3,1,5};
        int count=0;
        int candidate=0;
       for (int i : nums) {
        if(count==0){
            candidate=i;
        }
        if(i==candidate){
            count++;
        }else{
            count--;
        }
        
       }
       System.out.println(candidate);
        
       
    }

}
