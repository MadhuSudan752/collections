package com.leetcodeproblems;

public class PrimeNumbers {

    public static void main(String[] args) {
        int n = 30;
        int number = 0;
        for (int i = 1; i <= n; i++) {
            int count = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }
            if (count == 2) {
                number++;
                System.out.println(i);
            }
        }
        System.out.println(number);
    }

}
