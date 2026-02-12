package com.sortedset;

import java.util.SortedSet;
import java.util.TreeSet;

public class SortInDesc {

	public static void main(String[] args) {
		SortedSet<Integer> s=new TreeSet<>();
		s.add(1);
		s.add(3);
		s.add(4);
		s.add(8);
		s.add(5);
		System.out.println(s.reversed());

	}

}
