package com.interfacepractice;

public class MobileUsser implements MobileCompany {

    @Override
    public void goodCamera() {
        System.out.println("cemera block");
    }

    @Override
    public void goodPreformence() {
        System.out.println("Performence block");

    }

    @Override
    public void goodDesign() {
        System.out.println("Design block");

    }
    public void na(){
        System.out.println("fhgfffgfg");
    }
    
    // public void betterDurability(){
    //     System.out.println("betterDurability block in own class");
    // }
   
    public static void main(String[] args) {
        MobileUsser mblMobileUsser = new MobileUsser();
        mblMobileUsser.goodCamera();
        mblMobileUsser.goodPreformence();
        mblMobileUsser.goodDesign();


        mblMobileUsser.betterDurability();
    }

}
