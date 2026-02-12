package com.java8features;

import java.util.function.Function;
import java.util.function.Predicate;

public class EvenOrODD {

	public static void main(String[] args) {

		Predicate<Integer> p = i -> i % 2 == 0;
		if (p.test(3)) {
			System.out.println("even");
		} else {
			System.out.println("odd");
		}

		Function<Integer, String> f = (i) -> i % 2 == 0 ? "even" : "odd";
		System.out.println(f.apply(2));
	}

}
