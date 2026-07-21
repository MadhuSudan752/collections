package com.comparators;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class A {
    int number;
    String name="";
    public A(int number,String name){
        this.number=number;
        this.name=name;
    }
    final int a=12;
    int b;
    public static void main(String[] args) {
        Set<Integer> set = new TreeSet<>();
        set.add(12);

        Integer[] array = { 1, 3, 67, 0, 3, 53, 2 };

        Arrays.sort(array);

        System.out.println(Arrays.toString(array));

        List<Integer> list = new ArrayList<>(Arrays.asList(array));
        Collections.sort(list);
        System.out.println(list);

        Object[] objects = { 1, 23, 2, 1, 32 };
        System.out.println(Arrays.toString(objects));

        List<A> list2=new ArrayList<>();
        list2.add(new A(2,"sudan"));
        System.out.println(list2);


       

    }

}
