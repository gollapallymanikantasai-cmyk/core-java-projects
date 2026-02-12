package com.collectionss;

import java.util.ArrayList;
import java.util.Collection;

public class Test5 {

	public static void main(String[] args) {
		Collection<Integer> c=new ArrayList<Integer>();
		c.add(1);
		c.add(2);
		c.add(3);
		c.add(4);
		System.out.println(c);
		c.clear();
		System.out.println(c);
	}
}
