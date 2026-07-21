package com.arrays;
public class jaggleArray {
    public static void main(String[] args) {
        int a[][]=new int[3][];
        //define columns
        a[0]=new int[4];
        a[1]=new int[3];
        a[2]=new int[6];

        a[0][0]=11;
        a[0][1]=11;
        a[0][2]=11;
        a[0][3]=11;

        a[1][0]=11;
        a[1][1]=11;
        a[1][2]=11;

        a[2][0]=11;
        a[2][1]=11;
        a[2][2]=11;
        a[2][3]=11;
        a[2][4]=11;
        a[2][5]=11;
        //intilazation same as two dimensional arrays
        // no.of initilazation types
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                System.out.print(a[i][j]+" ");
            }System.out.println( );
        }
    }

}
