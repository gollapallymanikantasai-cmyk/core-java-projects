package com.arrayspractice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Char {

	public static void main(String[] args) {
		char[] a = { 'a', 'b', 'c' };
		char[] b = { 'c', 'd', 'e' };
		Set<Character> s1=new HashSet<>();
		Set<Character> s2=new HashSet<>();
		Set<Character> g=new HashSet<>();
		for(char e:a) {
			s1.add(e);
		}
		for(char e:b) {
			s2.add(e);
		}
		g.addAll(s1);
		g.addAll(s2);
		s1.retainAll(s2);
		
		
		g.removeAll(s1);
		System.out.println(g);
		
	}

}
