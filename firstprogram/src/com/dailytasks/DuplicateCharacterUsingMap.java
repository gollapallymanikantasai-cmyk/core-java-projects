package com.dailytasks;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class DuplicateCharacterUsingMap {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your words:");
		String s=sc.nextLine();
		char[] c=s.toCharArray();
		Map<Character,Integer> map=new HashMap<>();
		Map<Character,Integer> map1=new HashMap<>();
		for(char e:c) {
			if(map.containsKey(e)) {
				map.put(e, map.get(e)+1);
			}else {
				map.put(e, 1);
			}
		}
		
		Set<Entry<Character,Integer>> en=map.entrySet();
		for(Entry<Character,Integer> entry:en) {
			if(entry.getValue()>1) {
				map1.put(entry.getKey(), entry.getValue());
			}
		}
		System.out.println(map1);
	}

}
