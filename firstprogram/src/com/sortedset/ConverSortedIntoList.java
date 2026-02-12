package com.sortedset;

import java.util.ArrayList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

public class ConverSortedIntoList {

	public static void main(String[] args) {
		SortedSet<Integer> s=new TreeSet<>();
		s.add(1);
		s.add(2);
		s.add(3);
		s.add(4);
		List<Integer> l=new ArrayList<>();
		l.addAll(s);
		System.out.println(l);

	}

}
