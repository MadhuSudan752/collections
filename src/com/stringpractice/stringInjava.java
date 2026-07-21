package com.stringpractice;

import java.util.Arrays;

public class stringInjava {

    public static void main(String[] args) {
        // String is used for handling the text and store the text

        // String is literal

        // string pool memory store only strings

        // object string is stored in different memory

        stringInjava injava = new stringInjava();
        injava.FourthFiveMethods();

        // **** System.out.println(new stringInjava());

    }

    public void equalsMethod() {
        String name = "Madhu";// one type
        String s1 = new String("Madhu");// another type or object create
        String s2 = new String("Madhu");
        String s3 = new String("Madhu");
        if (name.equals(s1)) {
            System.out.println("yes");
        } else {
            System.out.println("out");
        }

        System.out.println(name == s2);// memory are different
        System.out.println(s1.equals(s3));
    }

    public void concatination() {
        String name = "madhu";
        String name2 = "sudan";

        System.out.println(name + name2);

    }

    public void FirstFiveMethods() {

        String s1 = "madhusudan";
        String s11 = "sudan";
        // String s2 = "MADHUSUDAN";
        String s3 = "MadhuSudan";

        System.out.println(s1.equalsIgnoreCase(s3));
        System.out.println(s1.equals(s3));

        System.out.println(s1.contains(s11));// charecter or subtring present or

        System.out.println(s1.contains("suda"));

        System.out.println(s1.startsWith("mad"));
        System.out.println(s1.endsWith("mad"));

    }

    public void SecondFiveMethod() {

        String s5 = "  madhu  ";
        String s6 = "MADHU sudanB ";

        System.out.println(s5.length());// print how many charecters and include the spaces
        System.out.println(s5.trim().length());// avoid white spaces start and end
        System.out.println(s6.toLowerCase());
        System.out.println(s6.toUpperCase());
        System.out.println(s6.toCharArray());
        char[] a = s6.toCharArray();
        for (char b : a) {
            System.out.print(b + " ");
        }

    }

    public void ThirdFiveMethods() {
        String s1 = "madhusudan";
        String s11 = "madhu sudan bandari@angrajpally chennur";

        String[] arr = { "Madhu", "Sudan", "Bandari", "Ang" };
        System.out.println(Arrays.toString(arr));

        System.out.println(s1.indexOf("u"));
        System.out.println(s1.lastIndexOf("u"));
        System.out.println(s1.substring(1, 4));
        System.out.println(Arrays.toString(s11.split("@")));
        System.out.println(s1.charAt(5));

    }

    public void FourthFiveMethods() {

        String s1 = "madhusudan";
        String s2 = "Bandari";
        String s11 = "madhu sudan bandari angrajpally chennur madhu";
        System.out.println(s1.replace(s1, s2)); // String also replaced
        System.out.println(s11.replace('u', 'm'));
        System.out.println(s11.replaceAll("madhu", "bms"));

        String s23 = "1234";
        System.out.println(Integer.valueOf(s23));
        int i = 12344;
        System.out.println(Float.valueOf(i));
        System.out.println(String.valueOf(i));

        // String s123=new String("madhusudan");
        // System.out.println(s123.length());

        String name = "   ";
        String name1 = "";
        System.out.println(name.isBlank());
        System.out.println(name.isEmpty());
        System.out.println(name1.isEmpty());
        System.out.println(name.trim().isEmpty());

    }
}
