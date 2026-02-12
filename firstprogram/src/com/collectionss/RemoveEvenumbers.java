package com.collectionss;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RemoveEvenumbers {

	public static void main(String[] args) {
		
		List<Integer> l=new ArrayList<>();
		List<Integer> l1=new ArrayList<>();

		for(int i=1;i<=10;i++) {
			l.add(i);
		}
		
		for(Integer e:l) {
			if(e%2==0) {
				l1.add(e);
			}
		}
		
		if(l.containsAll(l1)) {
			l.removeAll(l1);
		}
		System.out.println(l);
		System.out.println(l1);

	}

}
