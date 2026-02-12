package com.collectionss;

import java.util.ArrayList;
import java.util.Collection;

public class Test8 {

	public static void main(String[] args) {
		Collection<Integer> c=new ArrayList<>();
		c.add(1);
		c.add(2);
		c.add(3);
		Collection<Integer> c1=new ArrayList<>();
		c1.add(1);
		c1.add(2);
		c1.add(3);
		System.out.println(c.equals(c1));
		System.out.println(c1);

	}

}
