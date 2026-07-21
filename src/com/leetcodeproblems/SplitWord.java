package com.leetcodeproblems;

import java.util.Arrays;

public class SplitWord {
    public static void main(String[] args) {
        String name="Today is a nice day madhu";
        String[] name2=name.split(" ");
        int maxLength=0;

        for(int i=0;i<=name2.length;i++){

            maxLength=name2[name2.length-1].length();
            break;

        }
        
        System.out.println(maxLength);
    }

}
