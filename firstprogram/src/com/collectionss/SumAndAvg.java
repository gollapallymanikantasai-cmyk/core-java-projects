package com.collectionss;

import java.util.ArrayList;
import java.util.List;

public class SumAndAvg {

	public static void main(String[] args) {
		
		List<Integer> l=new ArrayList<>();
		for(int i=0;i<10;i++) {
			l.add(i);
		}
		int sum=0;
		int avg=0;
		for(Integer e:l) {
			sum+=e;
		}
		avg=sum/l.size();
		System.out.println(sum);
		System.out.println(avg);

	}

}
