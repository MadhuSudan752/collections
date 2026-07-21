package com.leetcodeproblems;

import java.util.ArrayList;
import java.util.List;

public class LetterToNumber {
    public static void main(String[] args) {
        String name = "MI";
        char[] charArray = name.toCharArray();
        List<Character> characters = new ArrayList<>();
        for (char c : charArray) {
            if (!characters.contains(c))
                characters.add(c);
        }
        System.out.println(characters);
        int sum=0;
        for (Character character : characters) {
            sum=sum+(int)character;
        }
        System.out.println(sum);
    }

}
