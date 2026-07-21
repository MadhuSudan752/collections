package collections.com;

import java.util.Arrays;
import java.util.Vector;

public class VectorPart2 {
    public static void main(String[] args) {
        Vector v1 = new Vector<>();
        v1.add(23);
        v1.add("madhu");

        v1.add(0, 43);
        System.out.println(v1);
        v1.add(32);
        v1.add("madhusudan");
        v1.add("sudan");
        v1.add("bms");
        v1.add("sudanmadhu");

        v1.add(null);
        // System.out.println(v1);

        Vector vector = new Vector<>();
        System.out.println(vector.addAll(v1));
        // System.out.println(vector.add(21));
        System.out.println(vector);
        vector.remove("sudanmadhu");
        System.out.println(vector);
        System.err.println(v1.contains("madhu"));
        System.out.println(v1.containsAll(vector));
        System.out.println(v1.getFirst());
        System.out.println(v1.getLast());
        v1.add("madhu");
        System.out.println(v1);
        System.out.println(v1.indexOf("madhu"));
        System.out.println(v1.lastIndexOf("madhu"));
        System.out.println(v1.lastElement());
        System.out.println(v1.firstElement());
        System.out.println(v1.getLast());
        System.out.println(v1.getFirst());

        Object[] array = v1.toArray();
        System.out.println(Arrays.toString(array));

      

        int index = v1.indexOf("madhu");

        
        v1.set(index,21);
        System.out.println(v1);
        
        Object string = v1.get(2);
        System.out.println(string);
        
        Vector vector2 = new Vector(Arrays.asList(array));
        System.out.println(vector2);
        vector2.add("robo");
        System.out.println(vector2.size());
        System.out.println(vector2.capacity());
        
        Object index1 = "madhu";
        System.out.println(index1);
        System.out.println(v1);
        // v1.clear();
        System.out.println(v1);

        Object[] array2=new Object[]{1,"madhu",2.43,"sudan",'a'};
        Vector l1 = new Vector(Arrays.asList(array2));
        System.out.println(l1.size());
        l1.add("madhu");
        System.out.println(l1.capacity());

       
    }

}
