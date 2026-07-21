package collections.com;

import java.util.*;

public class ArrayListPractice {
  public static void main(String[] args) {
    Integer[] arr = new Integer[] { 1, 2, 3, 4, 5, 6 };
    ArrayList<Integer> al1 = new ArrayList<>(Arrays.asList(arr));
    System.out.println(al1);
    System.out.println(al1.size());

    for(Integer integer : al1){
      System.out.println(integer);
    }
  Integer name =28;
  }
}