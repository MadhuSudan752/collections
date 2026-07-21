package collections.com;
import java.util.Map.Entry;
import java.util.*;

public class MapPart2 {
    public static void main(String[] args) {

        /*
         * Object[] obj = new Object[] { 1, 2, true, "madhu" }; for (Object object :
         * obj) { System.err.println(object=="madhu"); }
         */

        Map map = new Hashtable();
        map.put(101, "sathya");
        map.put(102, "alice");
        map.put(103, "robo");

        Map<Integer, String> map2 = new TreeMap<>();
        map2.put(121, "madhu");
        map2.put(131, "alice");
        map2.put(141, "robo");
        map2.put(151, "john");
        map2.put(161, "rama");

        Set<Integer> keys = map2.keySet();// for retrivel of keys
        for (Integer key : keys) {
            System.out.println(key);
        }

        // System.out.println(map2.values());
        System.out.println();

        Collection<String> values = map2.values();// for retrivel of values
        for (String value : values) {
            System.out.println(value);

        }

        System.out.println();

        // System.out.println(map2.get(121));
        // System.out.println(map2.keySet());

        // for get key and value

        Set<Integer> keys2 = map2.keySet();
        for (Integer key2 : keys2) {
            System.out.println(key2 + " " + map2.get(key2));
        }

        // map2.remove(121,"madhu");
        System.out.println();

        Set<Integer> key3 = map2.keySet();
        for (Integer key2 : key3) {
            System.out.println(key2 + " " + map2.get(key2));
        }

        // System.out.println(map2.keySet()+" "+map2.values());

        // map2.put(121, "null");

        System.out.println(map2.values());

        map2.putIfAbsent(121, "susdan");
        System.out.println(map2.values());

        map2.replace(121, "sudanmadhu");
        System.out.println(map2.values());
        System.out.println(map2);// direct print key and value

        Set<Entry<Integer, String>> entry = map2.entrySet();
        for (Entry<Integer, String> entry2 : entry) {
            System.out.println(entry2);
        }

        Integer number = new Integer(1234);
        System.out.println(number);

    }

}
