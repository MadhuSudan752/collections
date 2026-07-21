package com.interfacepractice;

public interface MobileCompany {
     void goodCamera();
    public void goodPreformence();
    public void goodDesign();

    default void betterDurability(){
        System.out.println(" default betterDurability block");
        reUseCode();
    }
    static void betterUpdates(){
        System.out.println(" static betterUpdates block");
        privaeStaticCode();
    }

    //private 9 version introduce

    private void reUseCode(){
        System.out.println("private block in interface");
    }
    private static void privaeStaticCode(){//static lo non static pettadaniki use chesilli
        System.out.println("private static code idhi");

    }

    

}
