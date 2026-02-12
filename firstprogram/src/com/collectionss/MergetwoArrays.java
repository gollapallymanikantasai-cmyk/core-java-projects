package com.collectionss;

import java.util.ArrayList;
import java.util.List;

public class MergetwoArrays {

	public static void main(String[] args) {
		
		List<Integer> l=new ArrayList<>();
		l.add(1);
		l.add(2);
		l.add(3);
		l.add(4);
		l.add(5);
		List<Integer> l1=new ArrayList<>();
		l1.add(6);
		l1.add(7);
		l1.add(8);
		l1.add(9);
		List<Integer> l2=new ArrayList<>();
		l2.addAll(l);
		l2.addAll(l1);
		System.out.println(l2);

	}

}
