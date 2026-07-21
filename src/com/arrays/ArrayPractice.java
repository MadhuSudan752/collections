package com.arrays;

import java.util.Scanner;

public class ArrayPractice {
    public static void main(String[] args) {
        ArrayPractice aP = new ArrayPractice();
       aP.reverseArray();
      

    }

    public void AssignValues() {
        int[] ar;
        ar = new int[5];
        int sum = 0;
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < ar.length; i++) {
            ar[i] = scanner.nextInt();
        }
        for (int i = 0; i < ar.length; i++) {
            sum = sum + ar[i];
        }
        System.out.println(sum);
        scanner.close();
    }

    public void FindAvg() {
        int[] array;
        array = new int[] { 2, 5, 3, 9, 6 };
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum = sum + array[i];
        }
        int avg;
        avg = sum / array.length;
        System.out.println(avg);

    }

    public void mergeArray() {
        String[] name1 = new String[] { "madhu", "sudan", "bandari" };
        String[] name2 = new String[] { "sudan", "mandh", "bandari" };
        int fingLength = name1.length + name2.length;
        String[] name3 = new String[fingLength];

        for (int i = 0; i < name1.length; i++) {
            name3[i] = name1[i];
        }
        int x = name1.length;
        int z = 0;
        while (x < name3.length) {

            name3[x] = name2[z];
            x++;
            z++;

        }

        for (int m = 0; m < name3.length; m++) {
            System.out.print(name3[m] + " ");
        }

    }

    public void maxNumber() {
        int[] array = new int[] { 1, 2, 12, 3, 34, 3, 2, 9, 8, 18 };
        int max = 0;
        int index = 0;
        for (int i = 0; i < array.length; i++) {
            if (max < array[i]) {
                max = array[i];
                index = i;
            }

        }
        System.out.println(" the maximum number is :"+max + " the index is :" + index);

    }

    public void lowesLength() {

        String names[]=new String[]{"madhu","sudan","vadde","bhavani","ma"};
        int firstLength=names[0].length();
        int index=0;
        
        for(int i=0;i<names.length;i++){
            if(firstLength>names[i].length()){
                firstLength=names[i].length();

                index=i;
            }
           
        } 
        System.out.println("lowest name is :"+names[index]+" the length of name is :"+firstLength);
            System.out.println(index);
    }

    public void reverseArray(){
        String[] names = new String[]{"madhu","sudan","bandari"};
       int arrayLength=names.length;
       int minusOneLength=arrayLength-1;
       for(int i=minusOneLength;i>=0;i--){
        System.out.print(names[i]+" ");
    
       } 
       
    }


}
