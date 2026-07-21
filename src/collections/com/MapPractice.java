package collections.com;

import java.util.*;

public class MapPractice {
    public static void main(String[] args) {
        Map<Integer, String> mp = new Hashtable<>();
        mp.put(504201, "chennur");
        mp.put(504202, "mancheial");
        mp.put(504203, "adilabad");
        mp.put(504204, "telangana");
        //mp.put("madhu",1234);

        // retrival keys

        // Set<Integer> keys = mp.keySet();
        // for (Integer obj:keys) {
        // System.out.println(obj+">>>>>"+mp.get(obj));
        // }
        // Collection<String> city=mp.values();
        // for (String obj:city) {
        // System.out.println(obj);
        // }

        // mp.remove(504201);

        // mp.replace(504201, "ang");
        // mp.putIfAbsent(504201,"madhu");

        // mp.putIfAbsent(504211,"madhu");

        // System.out.println(mp.containsKey(504202));
        // System.out.println(mp.containsValue("madhu"));
        // System.out.println(mp.size());

        Set<Map.Entry<Integer, String>> se = mp.entrySet();
        for (Map.Entry<Integer, String> entries : se) {
            Integer key = entries.getKey();
            String name = entries.getValue();
            System.err.println(key+" "+name);
        }

        Object[] obj = new Object[]{1,2,true,"madhu"};
        for (Object object : obj) {
            System.err.println(object);
        }

    }
}
