package com.collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MAp {
	
	public static void main(String[] args) {
		Map<Integer,Integer> m=new HashMap<>();
		m.put(1, 98);
		m.put(4,100);
		m.put(2, 100);
		m.put(5, 87);
		m.put(3, 56);
	
		Set<Entry<Integer,Integer>> e=m.entrySet();
		int id1=0;
		int id2=0;
		int max=0;
		int min=100;
		for(Entry<Integer,Integer> en:e) {
			if(en.getValue()>max) {
				max=en.getValue();
				id1=en.getKey();
			}
			if(en.getValue()<min) {
				min=en.getValue();
				id2=en.getKey();
			}
		}
		System.out.println("id: "+ id1+", top marks: "+max);
		System.out.println("id: "+id2+", least marks: "+ min);
		
	}

}
