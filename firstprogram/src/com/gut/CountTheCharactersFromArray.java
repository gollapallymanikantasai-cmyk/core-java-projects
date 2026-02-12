package com.gut;

import java.util.ArrayList;
import java.util.List;

public class CountTheCharactersFromArray {

	public static void main(String[] args) {
		
//		String s="banana";
//		char[] c=s.toCharArray();
//		Map<Character,Integer> map=new HashMap<>();
//		for(char e: c) {
//			if(!map.containsKey(e)) {
//				map.put(e,1 );
//			}else {
//				map.put(e, map.get(e)+1);
//			}
//		}
		
//		Function<String,Map> f=(s)->{
//			char[] c=s.toCharArray();
//			Map<Character,Integer> map=new HashMap<>();
//			for(char e: c) {
//				if(!map.containsKey(e)) {
//					map.put(e,1 );
//				}else {
//					map.put(e, map.get(e)+1);
//				}
//			}return map;
//		};
//
//		System.out.println(f.apply("banana"));
		
		String name="banana";
		char[] c=name.toCharArray();
		List<Character> l=new ArrayList<>();
		for(char e:c) {
			l.add(e);
		}
		long count=l.stream().count();
		System.out.println(count);
		
	}

}
