package com.java8features;

import java.util.function.Function;

public class LengthFinder {

	public static void main(String[] args) {
		
		Function<String,Integer> f=i->i.length();
		System.out.println(f.apply("manikantasai"));

	}

}
