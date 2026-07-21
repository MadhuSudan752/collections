package com.arrays;

public class examplePractice {
    public static void main(String[] args) {

        examplePractice ep = new examplePractice();
        // Object[] arr = new Object[]{2,2,"madhu"};
        // System.out.println(arr[2]);
        ep.largeEle();
       //array();

    }

    public void largeEle() {
        int[][] arr = new int[][] { 
            { 0, 60, 3, 4 }, 
            { 54, 12, 3, 32 }, 
            { 1, 72, 88, 4 }, 
            { 76, 2, 99, 4 } };

        int posi = 0;
        int[] arr2 = new int[10];

        int large = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (large < arr[i][j]) {
                    large = arr[i][j];
                   

                    arr2[posi] =large;
                    posi++;

                }
            }
        }

        for (int i = 0; i < arr2.length; i++) {
       if(arr2[i]==0){
         System.out.print(arr2[i-2]+" second largest element");
        break;
       }else{
        System.out.println(arr2[i]+" ");
        }
        }

    }


    public static void array(){
        int[] arr = new int[]{1,2,3,4,5,6,78};
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
    }

   
}
