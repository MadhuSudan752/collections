package com.leetcodeproblems;
import java.util.*;

public class CommonElements {
    public static void main(String[] args) {
        int[] array1=new int[]{1,2,3,4,5,6};
        int[] array2=new int[]{1,22,55,6};
        Integer[] newArray=new Integer[array1.length];

        for(int i=0;i<array1.length;i++){
            for(int j=0;j<array2.length;j++){
                if(array1[i]==array2[j]){
                   newArray[i]=array1[i];
                }
            }
        }

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(newArray));
        System.out.println(list);
        //list.removeAll(null);
       // System.out.println(list);
        Set<Integer> integers = new HashSet<>(Arrays.asList(newArray));
        System.out.println(integers);
        integers.remove(null);
      
        
    }

}
