package com.interfacepractice;

public interface laptop{

    public void processor();

    public void grphicCard();

    public void ssd();

    public void i5();

    default void security(){
        System.out.println("add security feature:");
    }
    static void security1(){
        System.out.println("add security 1 feature:");
    }
    default void dhdh(){
        
    }

}
