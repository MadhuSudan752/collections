package collections.com;

import java.util.Arrays;
import java.util.Vector;

public class VectorClass {
	public static void main(String[] args) {
		/*
		 * Vector v1 = new Vector(); Object[] arr2 = new Object[] { 1, 2, 3, 4, 5 };
		 * v1.add("madhusudan"); v1.add("raju"); v1.add(0, "purush"); v1.add("sidhu");
		 * v1.add(1); v1.add(2); v1.add(5); v1.add(2, 34); v1.add("madhu"); v1.add(1);
		 * v1.add("last one"); v1.add("last madhu"); // System.out.println(v1.size());
		 * // System.out.println(v1); Vector v2 = new Vector(); v2.add(53434);
		 * v2.add(453); v2.add(000); v2.add(6); v2.add(3); v2.add(9); v1.addAll(v2); //
		 * System.out.println(v1); // System.out.println(v1.size());
		 * 
		 * // System.out.println(v1.get(0)); // v1.remove(0); //
		 * v1.remove("last madhu"); // v1.removeAll(v2); // System.out.println(v1); //
		 * v1.clear(); // System.out.println(v1); Vector v3 = new Vector(); v3.add(6);
		 * v3.add(6); v3.add(9);
		 * 
		 * // System.out.println(v1.containsAll(v3));
		 * 
		 * // System.out.println(v1.get(0)); v1.set(0, "madhusu"); //
		 * System.out.println(v1);
		 * 
		 * Object[] obj = v1.toArray(); System.out.println(Arrays.toString(obj));
		 * 
		 * Vector v = new Vector<>(Arrays.asList(arr2)); System.out.println(v);
		 * 
		 * System.out.println();
		 */

		Vector<Integer> v4 = new Vector<>();
		v4.add(7);
		v4.add(56);
		v4.add(85);
		v4.add(34);
		v4.add(21);
		System.out.println(v4.size());
		System.out.println(v4.capacity());
		System.out.println(v4.get(4));
		System.out.println(v4);
		v4.set(0, 555);
		System.out.println(v4);

		Vector v5 = new Vector<>();
		v5.add(34);
		// v5.add("madhu");
		// v5.add("madhu");
		// v5.add("madhu");
		System.out.println(v5);
		v4.addAll(0, v5);
		// System.out.println(v4);
		for (Object object : v5) {
			System.out.println(object);

		}

	}
}
