package com.collectionss;

import java.util.ArrayList;
import java.util.List;

public class Test13 {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>();
		l.add(1);
		l.add(2);
		l.add(3);
		l.add(4);
		l.set(0, 5);
		System.out.println(l);

	}

}
