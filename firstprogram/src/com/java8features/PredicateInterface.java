package com.java8features;

import java.util.function.Predicate;

public class PredicateInterface {

	public static void main(String[] args) {
		
		Predicate<Integer> p=(n)->{
			int count=0;
			for(int i=1;i<=n;i++) {
				if(n%i==0) {
					count++;
				}
			}
			if(count==2) {
				return true;
			}
			return false;
		};
		
		System.out.println(p.test(3));

	}

}
