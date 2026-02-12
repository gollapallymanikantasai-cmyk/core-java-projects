package com.collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class CountOfCharacters {

	public static void main(String[] args) {
		String s="java";
		char[] c=s.toCharArray();
		Map<Character, Integer> m=new HashMap<>();
		for(char e: c) {
			if(m.containsKey(e)) {
				m.put(e, m.get(e)+1);
			}else {
				m.put(e, 1);
			}
		}
		Set<Entry<Character,Integer>> set=m.entrySet();
		for(Entry<Character,Integer>d:set) {
			System.out.println(d.getKey()+" "+d.getValue());
		}
	}

}
