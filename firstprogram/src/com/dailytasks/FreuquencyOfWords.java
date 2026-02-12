package com.dailytasks;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FreuquencyOfWords {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[] a=s.split(" ");
		Map<String,Integer> map=new HashMap<>();
		for(String e:a) {
			if(map.containsKey(e)) {
				map.put(e, map.get(e)+1);
			}else {
				map.put(e, 1);
			}
		}
		
		System.out.println(map);
	

	}

}
