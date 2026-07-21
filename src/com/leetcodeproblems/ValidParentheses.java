package com.leetcodeproblems;

import java.util.Stack;

public class ValidParentheses {
    public static void main(String[] args) {
        String parentheses = "[{}]";
        int ll = parentheses.length() / 2;
        char[] balence = parentheses.toCharArray();
        Stack<Character> stack = new Stack<>();
        boolean valid = true;
        int count = 0;

        for (char para : balence) {

            if (para == '[' || para == '{' || para == '(' || para == '<') {

                stack.push(para);

            }

            if (stack.isEmpty()) {
                valid = false;
                break;

            }
            char top = stack.pop();
            if (para == '[' && top == ']' || para == '{' && top == '}' || para == '(' && top == ')'
                    || para == '<' && top == '>') {
                count++;

            }

        }

        System.out.println(count == ll);
    }

}
