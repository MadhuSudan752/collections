package com.leetcodeproblems;

import java.util.ArrayList;

public class ValidAnagram {
    public static void main(String[] args) {
        String s = "madrhu";
        String target = "dhurma";
        boolean isan = true;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (target.length() != s.length()) {
                isan = false;

            } else if (!target.contains(String.valueOf(ch))) {
                isan = false;

            }

        }
        System.out.println(isan);
    }

}
