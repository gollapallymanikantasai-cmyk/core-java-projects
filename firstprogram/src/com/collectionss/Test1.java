package com.collectionss;

import java.util.ArrayList;
import java.util.Collection;

public class Test1 {

	public static void main(String[] args) {
		Collection<Integer> c=new ArrayList<>();
		for(int i=0;i<=10;i++) {
			c.add(i);
		}
		System.out.println(c);

	}

}
