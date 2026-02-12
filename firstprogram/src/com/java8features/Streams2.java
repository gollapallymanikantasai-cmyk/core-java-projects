package com.java8features;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Streams2 {

	public static void main(String[] args) {
		
		List<List<String>> list=Arrays.asList(
				                Arrays.asList("a","b"),
				                Arrays.asList("c","d")
				                );
	    List<String> list1=list.stream().flatMap(List::stream).collect(Collectors.toList());
	    
	    System.out.println(list1);
	    
	}
}
