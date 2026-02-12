package com.sortedset;

import java.util.SortedSet;
import java.util.TreeSet;

public class WordsSort {

	public static void main(String[] args) {

		String[] a = { "mani", "adithya", "ajith", "krishna", "praveen" };
		SortedSet<String> s = new TreeSet<>();
		for (String e : a) {
			s.add(e);
		}
		System.out.println(s);
		System.out.println(s.contains("mani"));
		System.out.println(s.first());
		System.out.println(s.last());
		System.out.println(s.remove("adithya"));
		System.out.println(s);
		System.out.println(s.size());

	}

}
