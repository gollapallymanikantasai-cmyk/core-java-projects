package com.collectionss;

import java.util.ArrayList;
import java.util.List;

public class FindMaxAndMin {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>();
		for(int i=0;i<=10;i++) {
			l.add(i);
		}
		int max=0;
		int min=100;
		for(Integer e:l) {
			if(e>max) {
				max=e;
			}
			if(e<min) {
				min=e;
			}
		}
		System.out.println(max);
		System.out.println(min);

	}

}
