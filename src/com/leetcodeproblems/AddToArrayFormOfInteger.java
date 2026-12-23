package com.leetcodeproblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AddToArrayFormOfInteger {
    public static void main(String[] args) {
        int[] array = new int[] { 1, 2, 0, 0 };
        int k = 36;
        int total = 0;

        for (int i : array) {
            total+=i;
        }

        String str = Integer.toString(total + k);
        List<Integer> array2 = new ArrayList<>();
        for (int i = 0; i < str.length(); i++) {
            array2.add(str.charAt(i) - '0');

        }
        System.out.println(array2);

    }

}
