package com.abstract01;

public class HpUser extends ThirdParty1 {

    @Override
    public void followRulesForGuidence() {
        System.out.println("Guidence block");
    }

    @Override
    public void followRulesForMaitanence() {
        System.out.println("Maintenence block");
           }

    @Override
    public void noImplement() {
        System.out.println("no implemented block");

    }

}
