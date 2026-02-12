package com.collection;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class RemoveDuplicates2 {

	public static void main(String[] args) {
		
		List<Integer> l=Arrays.asList(1,2,2,1,1,4,5);
		Iterator<Integer> e=l.iterator();
		while(e.hasNext()) {
			if(e.next()==4) {
				e.remove();
			}
		}
		System.out.println(l);

	}

}
