package com.collection;

import java.util.ArrayList;
import java.util.List;

public class PrintAllElements {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>();
		for(int i=1;i<=10;i++) {
			l.add(i);
		}
		for(Integer e:l) {
			System.out.println(e);
		}

	}

}
