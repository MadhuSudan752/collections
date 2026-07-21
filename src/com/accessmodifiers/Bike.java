package com.accessmodifiers;

public class Bike {
    public int a = 10;
    private int b = 10;
    protected int c = 10;
    int cc = 10;

    public static void main(String[] args) {
        Bike bike = new Bike();
        bike.abc();
        // int cs = 10;
        DefaulsModifier dm = new DefaulsModifier();
        dm.sum();

    }

    {
        a = 12;
        b = 12;
        c = 12;
        System.out.println("non static code");
    }

    public Bike() {
        a = 12;
        b = 12;
        c = 10;
        System.out.println("constructor static code");
    }

    private void abc() {
        System.out.println(a + b + c);
    }

    protected void abcde() {
    }

}
