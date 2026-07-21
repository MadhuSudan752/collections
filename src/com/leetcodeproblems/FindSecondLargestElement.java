package com.leetcodeproblems;

public class FindSecondLargestElement {
    public static void main(String[] args) {

        int[][] array = new int[][] {
                { 6, 2, 8, 4 },
                { 3, 262, 2, 4 },
                { 431, 2, 43, 4 },
                { 1, 2, 452, 444 }
        };

        int large = 0;
        int secondLarg = 0;

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (large < array[i][j]) {
                    secondLarg = large;
                    large = array[i][j];
                } else {
                    if (array[i][j] > secondLarg && array[i][j] != large)
                        secondLarg = array[i][j];
                }
            }
        }
        System.out.println(large);
        System.out.println(secondLarg);
    }

}
