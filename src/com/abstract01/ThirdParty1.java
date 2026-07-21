package com.abstract01;

public abstract class ThirdParty1 implements BussinessDocument {
    public void followRulesForBuying(){
        System.out.println("Buying block");
    }
    public void followRulesForSelling(){
        System.out.println("selling block");
    }
    public abstract void noImplement();

}
