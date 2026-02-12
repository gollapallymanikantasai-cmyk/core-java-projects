package com.java8features;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Streams1 {

	public static void main(String[] args) {
		List<String> names=Arrays.asList("mani","kittu","sai","ajju","sathwik");
		List<String> sortedNames=names.stream().map(name->name+" sai").collect(Collectors.toList());
		System.out.println(sortedNames);
	}

}
