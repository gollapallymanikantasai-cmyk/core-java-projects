package com.java8features;

import java.util.function.Function;

public class FunctionInterface {

	public static void main(String[] args) {
		
		Function<String,Integer> f=(n)->n.length();
		System.out.println(f.apply("manisai"));

	}

}
