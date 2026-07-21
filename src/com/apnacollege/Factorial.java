package com.apnacollege;
public class Factorial {

    public static void main(String[] args) {
        System.out.println(fact(5));

    }

    public static int fact(int fact) {
        if (fact == 1)
            return 1;
        return fact * fact(fact - 1);
    }

}
