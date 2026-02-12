package com.collectionss;

import java.util.ArrayList;
import java.util.List;

public class Test12 {

	public static void main(String[] args) {
		List<Integer> li=new ArrayList<>();
		li.add(1);
		li.add(2);
		li.add(3);
		li.add(4);
		li.add(5);
		li.add(0, 0);
		li.add(2, 7);
		li.add(4, 9);
		System.out.println(li);

	}

}
