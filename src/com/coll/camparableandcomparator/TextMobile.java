package com.coll.camparableandcomparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TextMobile {

	public static void main(String[] args) {

		Mobile mobile1 = new Mobile("60 Fusion", "Motorola", 37000.00);
		Mobile mobile2 = new Mobile("iPhone 17", "Apple", 79900.00);
		Mobile mobile3 = new Mobile("Galaxy S25", "Samsung", 80999.00);
		Mobile mobile4 = new Mobile("OnePlus 13", "OnePlus", 69999.00);
		Mobile mobile5 = new Mobile("Pixel 10", "Google", 79999.00);
		Mobile mobile6 = new Mobile("Narzo 70", "Realme", 15999.00);
		Mobile mobile7 = new Mobile("Redmi Note 14", "Xiaomi", 17999.00);
		Mobile mobile8 = new Mobile("V40", "Vivo", 34999.00);
		Mobile mobile9 = new Mobile("F27 Pro", "Oppo", 27999.00);
		Mobile mobile10 = new Mobile("Edge 50 Pro", "Motorola", 31999.00);

		List<Mobile> mobileList = new ArrayList<Mobile>();

		mobileList.add(mobile1);
		mobileList.add(mobile2);
		mobileList.add(mobile3);
		mobileList.add(mobile4);
		mobileList.add(mobile5);
		mobileList.add(mobile6);
		mobileList.add(mobile7);
		mobileList.add(mobile8);
		mobileList.add(mobile9);
		mobileList.add(mobile10);

		Comparator<Mobile> cp = new Comparator<Mobile>() {

			@Override
			public int compare(Mobile o1, Mobile o2) {

				if (o1.price > o2.price)
					return 1;
				else if (o1.price < o2.price)
					return -1;
				else
					return 0;

			}
		};

		Collections.sort(mobileList, cp);

		for (Mobile mobile : mobileList) {
			System.out.println(mobile);
		}

	}

}
