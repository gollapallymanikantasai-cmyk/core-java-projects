package com.collectionss;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

public class Mobilee {

	public static void main(String[] args) {
		
		Mobile m1=new Mobile(3,"samsung","A22");
		Mobile m2=new Mobile(4,"oppo","A9");

		Mobile m3=new Mobile(1,"realme","c3");

		Mobile m4=new Mobile(2,"vivo","v5");
		
		List<Mobile> m=Arrays.asList(m1,m2,m3,m4);
		Collections.sort(m);
		ListIterator<Mobile> li= m.listIterator();
		while(li.hasNext()) {
			System.out.println(li.next());
		}
		
	}

}
