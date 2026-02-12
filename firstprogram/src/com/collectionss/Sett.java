package com.collectionss;

import java.util.SortedSet;
import java.util.TreeSet;

public abstract class Sett {

	public static void main(String[] args) {
		SortedSet<Integer> s=new TreeSet<>();
		s.add(1);
		s.add(2);
		s.add(3);
		s.add(4);
		System.out.println(s.first());
		System.out.println(s.last());
		System.out.println(s.subSet(1, 3));
		System.out.println(s);
	}
}
