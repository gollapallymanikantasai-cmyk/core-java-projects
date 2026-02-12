package com.collectionss;

import java.util.LinkedList;
import java.util.List;

public class Test14 {

	public static void main(String[] args) {
		List<Integer> li=new LinkedList<>();
		li.add(1);
		li.add(2);
		li.add(3);
		li.add(4);
		li.add(2, 4);
		System.out.println(li);

	}

}
