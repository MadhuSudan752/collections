package collections.com;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class SetPart2 {
    public static void main(String[] args) {
        HashSet<Integer> hashSet = new HashSet<>();
        System.out.println(hashSet);
        hashSet.add(43);
        hashSet.add(4);
        hashSet.add(4);
        hashSet.add(3);
        hashSet.add(476);
        hashSet.add(24);
        hashSet.add(0);
        System.out.println(hashSet);
        hashSet.remove(476);
        System.out.println(hashSet);
        System.out.println(hashSet.contains(23));

        for (Integer integer : hashSet) {
            System.out.println(integer);
        }

        LinkedHashSet<Integer> link = new LinkedHashSet<>();
        link.add(43);
        link.add(4);
        link.add(4);
        link.add(3);
        link.add(476);
        link.add(24);
        link.add(0);
        System.out.println(link);

        System.out.println();
        System.out.println("tree set");

        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(43);
        ts.add(4);
        ts.add(4);
        ts.add(3);
        ts.add(476);
        ts.add(24);
        ts.add(0);
        System.out.println(ts);

        System.out.println(ts.first());
        System.out.println(ts.last());
        // System.out.println(ts.remove(24));

        // System.out.println(ts.pollFirst());

        // System.out.println(ts.last());

        System.out.println(ts.subSet(23, 54));
        System.out.println(ts.descendingSet());
    }

}
