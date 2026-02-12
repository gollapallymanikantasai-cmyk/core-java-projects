package com.sortedset;

import java.util.SortedSet;
import java.util.TreeSet;

public class CreateSortedSet {

	public static void main(String[] args) {
		int[] a= {1,3,4,22,44,5,654};
		SortedSet<Integer> s=new TreeSet<>();
		for(int e:a) {
			s.add(e);
		}
		System.out.println(s);
		

	}

}
