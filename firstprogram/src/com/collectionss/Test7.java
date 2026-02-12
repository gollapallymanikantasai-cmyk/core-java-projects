package com.collectionss;

import java.util.ArrayList;
import java.util.Collection;

public class Test7 {

	public static void main(String[] args) {
		Collection<String> c=new ArrayList<>();
		c.add("mani");
		c.add("sai");
		Collection<String> c1=new ArrayList<>();
		c.addAll(c1);
		c1.add("saiii");
		System.out.println(c.containsAll(c1));
		

	}

}
