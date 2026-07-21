package com.stringpractice;

import java.util.Arrays;
import java.util.Scanner;

public class StringAssignment2 {
    public static void main(String[] args) {
        StringAssignment2 assignment2 = new StringAssignment2();

        assignment2.comparedString();

    }

    public void reverse() {
        // reverse a string

        Scanner sc = new Scanner(System.in);
        System.out.println("enter a words :");
        String word = sc.nextLine();
        char[] arr = word.toCharArray();

        // for(int i=0;i<arr.length;i++){
        // System.out.print(arr[i]+" ");
        // }

        for (int j = arr.length - 1; j >= 0; j--) {
            System.out.print(arr[j]);
        }

        sc.close();

    }

    public void Reverseword() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a words :");
        String word = sc.nextLine();

        String[] array = word.split(" ");

        for (int i = 0; i < array.length; i++) {

            char[] a = array[i].toCharArray();

            for (int j = a.length - 1; j >= 0; j--) {
                System.out.print(a[j] + "");
            }
            System.out.print(" ");

        }

        sc.close();

    }

    public void EvenOddPosition() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence :");
        String word = sc.nextLine();
        String NewArr[] = word.split(" ");
        for (int i = 0; i < NewArr.length; i++) {
            if (i % 2 == 0 || i == 0) {
                char[] a = NewArr[i].toCharArray();
                for (int j = a.length - 1; j >= 0; j--) {
                    System.out.print(a[j] + "");
                }
            } else {
                System.out.print(NewArr[i].toUpperCase() + " ");
            }
            System.out.print(" ");
        }

        sc.close();
    }

    public void findUpperLower() {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();
        char[] a = sentence.toCharArray();
        int UpperCount = 0;
        int LowerCount = 0;
        int DigitCount = 0;
        int SpecialCount = 0;
        for (int i = 0; i < a.length; i++) {
            if (Character.isUpperCase(a[i])) {
                UpperCount++;
            } else if (Character.isLowerCase(a[i])) {
                LowerCount++;

            } else if (Character.isDigit(a[i])) {
                DigitCount++;

            } else {
                SpecialCount++;
            }
        }
        System.out.println(UpperCount + " upper cases");
        System.out.println(LowerCount + " lower cases ");
        System.out.println(DigitCount + " digits");
        System.out.println(SpecialCount + " special characters");

        sc.close();
        // pending ascii value program

    }

    public void FindRepeated() {

        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();
        char[] a = sentence.toCharArray();
        char temp;
        char[] temp2 = new char[10];

        for (int i = 0; i < a.length; i++) {
            temp = a[i];

            for (int j = 1; j < a.length; j++) {
                if (i == j) {
                } else if (temp == a[j]) {
                    System.out.println(a[j] + " is  first repeated value");
                    break;

                }

            }

        }

        for (int i = 0; i < temp2.length; i++) {
            System.out.print(temp2[i] + " ");
        }
        sc.close();

    }

    public void wordsPosition() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a word :");
        String words = sc.nextLine();
        String[] arr = words.split(" ");
        String[] arr2 = new String[5];
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0 || i == 0) {

            } else {
                arr2[i - 1] = arr[i];
            }
        }
        System.out.println(Arrays.toString(arr2));

        sc.close();
    }

    public void maxLengthOfString() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a word :");
        // String[] arr=new String[5];
        // for(int i=0;i<arr.length;i++){
        // arr[i]=sc.nextLine();
        // }

        // or

        String words = sc.nextLine();
        String[] arr = words.split(" ");
        int maxLength = 0;
        int index = 0;
        for (int i = 0; i < arr.length; i++) {

            if (maxLength < arr[i].length()) {
                maxLength = arr[i].length();
                index = i;

            }

        }

        System.out.println(arr[index]);
        sc.close();

    }
    public void comparedString(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the name one");
        String name_1=sc.nextLine();
        System.out.println("enter the name two");
        String name_2=sc.nextLine();

        char[] a=name_1.toCharArray();
        char[] b=name_2.toCharArray();
        for(int i=0;i<a.length;i++){
            
            if(a[i]==b[i]){
                System.out.print(a[i]);
            }
            else{
                System.out.print("+");
            }

        }
        sc.close();

    }

}
