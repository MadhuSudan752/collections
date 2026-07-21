package com.apnacollege;

public class Part1 {
    int sum=0;
    public static void main(String[] args) {
        new Part1().print(1);
    }
    public  void print(int n) {
        sum=sum+n;
        if (n == 10) {//base case
            System.out.println(sum);
            return;
        }
        print(n + 1);//recursive call
    }
}
