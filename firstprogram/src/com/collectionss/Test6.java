package com.collectionss;

import java.util.ArrayList;
import java.util.Collection;

public class Test6 {

	public static void main(String[] args) {
		Collection<Integer> c=new ArrayList<>();
		c.add(1);
		c.add(2);
		c.add(null);
		System.out.println(c.contains(2));

	}

}
