package collections.com;

import java.util.*;

public class LinkedListPractice {
	public static void main(String[] args) {// same operations in vector and arrayList

		List<String> ll = new LinkedList<>();
		ll.add("madhu");
		ll.add("sudan");
		ll.add("bms");
		ll.add("suangdan");
		ll.add("mnb");

		System.out.println(ll);

		System.out.println(ll.size());

		// System.out.println(ll);
		ArrayList<Integer> al = new ArrayList<>();
		al.add(84);
		al.add(84);
		al.add(84);
		List<Integer> ll2 = new LinkedList<>();
		ll2.addAll(al);// ArrayList ni kuda add chesukvachu
		System.out.println(ll2);

	}
}
