package com.dailytasks;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DuplicatesUSingHashSet {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>();
		l.add(1);
		l.add(2);
		l.add(3);
		l.add(4);
		l.add(3);
		l.add(2);
 		Set<Integer> s=new HashSet<>();
		for(Integer i:l) {
			if(!s.add(i)) {
				System.out.print(i+" ");
			}
		}
		

	}

}
