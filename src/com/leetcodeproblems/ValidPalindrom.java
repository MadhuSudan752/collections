package com.leetcodeproblems;

public class ValidPalindrom {
    public static void main(String[] args) {
        String string = "0P";
        String valid=string.toLowerCase();
        String reverseString = "";
        char[] letter = string.toCharArray();
        char[] letter2 = valid.toCharArray();
        for (char c : letter) {
            if (Character.isLetter(c)||Character.isDigit(c))
                reverseString = c + reverseString;

        }
        String reverseString2 = "";
        for (char c : letter2) {
            if (Character.isLetter(c)||Character.isDigit(c))
                reverseString2 = reverseString2+c;

        }

        System.out.println(reverseString.toLowerCase().equals(reverseString2.toLowerCase()));
        System.out.println(string);
        System.out.println(reverseString2);
        System.out.println(reverseString);


    }

}
