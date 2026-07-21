package com.leetcodeproblems;

import java.util.Arrays;

public class SortArrayByparity {
    public static void main(String[] args) {
        int[] array = { 1,2,3,4,5,6,7,8,9};
        int index = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                int temp = array[index];
                array[index] = array[i];
                array[i] = temp;

                index++;

            }
        }
        System.out.println(Arrays.toString(array));
    }

}
