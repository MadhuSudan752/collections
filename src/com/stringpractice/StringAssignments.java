package com.stringpractice;

import java.util.Scanner;

public class StringAssignments {
    public static void main(String[] args) {

        StringAssignments a = new StringAssignments();

        a.reverseString();

    }

    public void RemoveSpaces() {
        String name = "   hello world  ";
        System.out.println(name.trim());

    }

    public void SimpleTasks() {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter a string:");
        String name = sc.nextLine();
        System.out.println(name.length());
        System.out.println(name.split(" ").length);
        sc.close();
    }

    public void FindOccurances() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter a string to find a occurrences:");
        String name1 = scanner.nextLine();

        char a[] = name1.toCharArray();
        System.out.println("enter target character:");
        char targetCharacter = scanner.next().charAt(0);
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (targetCharacter == a[i]) {
                count++;
            }

        }
        System.out.println(count);

        scanner.close();
    }



    public void reverseString(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your name");
        String name = sc.nextLine();
        char[] arr=name.toCharArray();
        String name2 =new String();
        for(int i=0;i<arr.length;i++){
            name2=arr[i]+name2;
        }
        System.out.println(name2);
        sc.close();
    }

}
