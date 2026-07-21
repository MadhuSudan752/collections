package com.stringpractice;
import java.util.Scanner;

public class examplePurpose {
    public static void main(String[] args) {
        String name = new String("");
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a word for split purpose");
        name = sc.nextLine();
        String[] arr = name.split(" ");
        for (int i = 0; i < arr.length; i++) {
            char[] a = arr[i].toCharArray();
            for (int j = 0; j < a.length; j++) {
                System.out.print(a[j] + " ");
            }
        }
        sc.close();
    }
}
