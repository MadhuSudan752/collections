package com.apnacollege;

public class BitManipulation {
    public static void main(String[] args) {
        // System.out.println("get bit");
        // int n=10;
        // int bi=1<<0;
        // if((n&bi)==0)
        //     System.out.println(0);
        // else
        //     System.out.println(1);

        // System.out.println("set bit");
        // int number=13;
        // int bitMask=1<<1;
        // int newNumber=number|bitMask;
        // System.out.println(newNumber);

        System.out.println("clear bit");
        int n=5;
        int bitMask=1<<2;
        int AndNot=~(bitMask);
        int newNumber=n&AndNot;
        System.out.println(newNumber);
       


    }
}
