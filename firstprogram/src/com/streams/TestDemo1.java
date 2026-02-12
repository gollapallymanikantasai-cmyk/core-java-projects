package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TestDemo1 {

	public static void main(String[] args) {
		
		List<Integer> l=Arrays.asList(1,3,2,4,5,6,10);
		List<Integer> l1=l.stream().filter(i->i>5).collect(Collectors.toList());
		l1.forEach(System.out::println);
		

	}

}
