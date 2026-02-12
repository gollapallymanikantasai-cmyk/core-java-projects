package com.collection;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicates {

	public static void main(String[] args) {
		List<Integer> l=Arrays.asList(1,1,1,2,2,3,4);
		Set<Integer> s=new HashSet<>();
		for(int i=0;i<l.size();i++) {
			s.add(l.get(i));
		}
		System.out.println(s);

	}

}
