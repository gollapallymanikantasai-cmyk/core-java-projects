package com.collectionss;

import java.util.SortedSet;
import java.util.TreeSet;

public class FindDuplicates {

	public static void main(String[] args) {
		int[] a= {1,3,4,5,2,4,56,2,1,1};
		SortedSet<Integer> s=new TreeSet<>();
		SortedSet<Integer> duplicates=new TreeSet<>();
		SortedSet<Integer> uniques=new TreeSet<>();
		for(int e:a) {
			if(!s.add(e)) {
				duplicates.add(e);
			}
		}
		for(int i=0;i<a.length;i++) {
			int count=0;
			for(int j=0;j<a.length;j++) {
				if(a[i]==a[j]) {
					count++;
				}
			}
			if(count==1) {
				uniques.add(a[i]);
			}
		}
		
		System.out.println(duplicates);
		System.out.println(uniques);
		System.out.println(s);
	}
}
