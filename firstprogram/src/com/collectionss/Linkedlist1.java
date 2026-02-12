package com.collectionss;

import java.util.LinkedList;
import java.util.List;

public class Linkedlist1 {

	public static void main(String[] args) {
		List<Integer> l=new LinkedList<>();
		l.add(1);
		l.add(2);
		l.add(3);
		l.add(4);
		l.add(5);
		System.out.println(l.getFirst());
		System.out.println(l.getLast());

	}

}
