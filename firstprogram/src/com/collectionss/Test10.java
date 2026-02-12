package com.collectionss;

import java.util.ArrayList;
import java.util.Collection;

public class Test10 {

	public static void main(String[] args) {
		Collection<Integer> c=new ArrayList<>();
		Collection<Integer> c1=new ArrayList<>();
		c.add(1);
		c.add(2);
		c.add(3);
		c1.add(1);
		c1.add(2);
		c1.add(3);
		System.out.println(c.hashCode()==c1.hashCode());
		System.out.println(c1.hashCode());

	}

}
