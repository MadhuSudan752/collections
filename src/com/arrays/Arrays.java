package com.arrays;
public class Arrays {
    public static void main(String[] args) {
        
    //    int[] i=new int[10];//ceate object
    //    /*
    //     * int i[]={1,2,3,4,5,6,7}//inisilaze the values
    //     here object created internally by java

    //     or

    //     int i[]=new int[]{1,2,3,4,5,6,7,8}
    //     this is also one way to create the array

    //     also create

    //     int i[];
    //     i=new int[]{1,3,4,5,6,7}
    //     */
        
    //    i[0]=19;
    //    i[1]=12;
    //    i[2]=10; 
    //    System.out.println(i.length+" the size of array");
    //    int sum=0;
    //     for(int j=0;j<i.length;j++){
    //        // System.out.println(i[j]);
    //         sum=sum+i[j];
    //     }
    //     System.out.println(sum);


  /*   String i[] = {"madhu", "sudan", "bandari"};
        String j[] = {"durga", "bhavani", "vadde"};
        
        // Create a new array to hold the combined elements of i and j
        String c[] = new String[i.length + j.length];
        
        // Copy elements from array i to array c
        System.arraycopy(i, 0, c, 0, i.length);
        
        // Copy elements from array j to array c
        System.arraycopy(j, 0, c, i.length, j.length);
        
        // Print the combined array
        for (String element : c) {
            System.out.println(element);
        }*/

    /*
    find maximum number in array along with index also
    
    int a[] = {11,45,67,85,12,43,98};
    int max=a[0];
    int ind=0;
    for(int i=1;i<a.length;i++){
        if(a[i]>max){
            max=a[i];
            ind=i;
        }
    }
    System.out.println("the maximum number is :"+max);
    System.out.println("the index is :"+ind);*/

    /*
    
find lowest length element 


    String name[]={"madhu","durga","mas","sidharth","ma","ajuputhala"};
   int len=name[0].length();
   int ind=0;
   for(int n=1;n<name.length;n++){
    if(name[n].length()<len){
        len=name[n].length();
        ind=n;

    }
   }
   System.out.println("the lowest lenth is :"+name[ind]);
   System.out.println("the index is :"+ind);*/

   /*
   reverse an array
   
   int a[]={1,2,3,4,5,6,7,8};
  int len=a.length;
  //System.out.println(len);
  int c[]=new int[a.length];
  
  //System.out.println(b);
  for(int i=0;i<a.length;i++){
    int b=len-1;
    c[i]=a[b];
    System.out.println(c[i]);
    len=len-1;
  }*/

  int a[]={1,2,3,4};
  //int b[]={5,6,7,8};
  //int len=a.length+b.length;
 // int c[]=new int[len];
  int i;
  for(i=0;i<a.length;i++);{
    System.out.println(a[i]);
    
    
    
    
    /*int a[];
        int b[];
        // adding two arrays
       a =new int[]{1,2,3,4,5};
       b=new int[]{6,7,8,9,0};
       int lena=a.length;
       int len=a.length+b.length;
       
       int c[];
       c=new int[len];
       
         for(int i=0;i<a.length;i++){
            c[i]=a[i];
         }
         for(int j=0;j<b.length;j++){
            c[lena+j]=b[j];
         }
         for(int x=0;x<c.length;x++){
            System.out.println(c[x]);
         }*/

  }

}



}
    

