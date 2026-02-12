package com.collectionss;

import java.util.ArrayList;
import java.util.Collection;

public class Test2 {

	public static void main(String[] args) {
		Collection<Integer> c=new ArrayList<>();
		Collection<Integer> c1=new ArrayList<>();
		Collection<Integer> c2 = new ArrayList<>();
		for(int i=0;i<=5;i++) {
			c.add(i);
			c1.add(i);
		}
		c2.addAll(c);
		c2.addAll(c1);
		System.out.println(c2);

	}

}
