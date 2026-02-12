package com.collectionss;

import java.util.ArrayList;
import java.util.Collection;

public class Test4 {

	public static void main(String[] args) {
		Collection<Integer> c=new ArrayList<>();
		Collection<Integer> c1=new ArrayList<>();
		c.add(1);
		c.add(2);
		c.add(3);
		c1.add(4);
		c1.add(5);
		c1.add(6);
		c.addAll(c1);
		System.out.println(c);
		c.retainAll(c1);
		System.out.println(c);

	}

}
