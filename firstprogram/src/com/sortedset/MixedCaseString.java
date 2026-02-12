package com.sortedset;

import java.util.SortedSet;
import java.util.TreeSet;

public class MixedCaseString {

	public static void main(String[] args) {
		
		String[] s= {"MAni","AdIthya","AJiTH"};
		SortedSet<String> e=new TreeSet<>();
		for(String i:s) {
			e.add(i);
		}
		System.out.println(e);

	}

}
