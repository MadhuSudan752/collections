package collections.com;
import java.util.*;

public class GenericsPurpose {
 public static void main(String[] args) {

   
    Collection<Integer> v = new Vector<>();
    Vector<String> vs = new Vector<>();
    v.add(1);
    v.add(2);
    v.add(4);
    v.add(null);
    System.err.println(v);

    vs.add("madhu");
    vs.add("sudan");
    vs.add("bandari");
    vs.add("bms");
    vs.add("chikiri");
  
    // int sum=0;
    // for(int value:v){
    //     sum+=value;
    // }
    // System.out.println(sum);



 }
}
