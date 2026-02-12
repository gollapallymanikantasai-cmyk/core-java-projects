package com.collection;

import java.util.ArrayList;
import java.util.List;

public class TestDemo1 {

	public static void main(String[] args) {
		int [] a = {1,2,3,4,5,6,7};
		List<Object> l = new ArrayList<>();
		for(int b:a) {
			l.add(b);
			
		}
		System.out.println(l);
		System.out.println(l.get(3));
		System.out.println(l.set(2, 9));
		System.out.println(l);
		System.out.println(l.remove(5));
		System.out.println(l);
		System.out.println(l.contains(l.indexOf(7)));
		
		

	}

}
