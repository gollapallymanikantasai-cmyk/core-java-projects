package com.collection;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class MirrorImage {

	public static void main(String[] args) {
		
		List<String> l=new ArrayList<>();
		l.add("manikanta");
		l.add("ajith");
		l.add("krisna");
		ListIterator<String> li=l.listIterator();
		while(li.hasNext()) {
			System.out.print(li.next()+" ");
		}
		System.out.print("|");
		while(li.hasPrevious()) {
			System.out.print(li.previous()+" ");
		}

	}

}
