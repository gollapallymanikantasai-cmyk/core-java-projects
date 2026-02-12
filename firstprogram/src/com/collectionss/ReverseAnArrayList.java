package com.collectionss;
 
import java.util.ArrayList;
import java.util.List;

public class ReverseAnArrayList {

	public static void main(String[] args) {
		
		List<Integer> l=new ArrayList<>();
		for(int i=0;i<=10;i++) {
			l.add(i);
		}
		
		System.out.println(l.reversed());

	}

}
