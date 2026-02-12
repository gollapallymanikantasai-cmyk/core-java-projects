package com.collectionss;

import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSett {

	public static void main(String[] args) {
		NavigableSet<Integer> n=new TreeSet<>();
		n.add(1);
		n.add(2);
		n.add(3);
		System.out.println(n);
		System.out.println(n.ceiling(2));
		System.out.println(n.floor(1));
		System.out.println(n.higher(1));

	}
}
