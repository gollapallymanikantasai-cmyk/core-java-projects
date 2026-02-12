package com.dailytasks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WindowSlide {

	public static void main(String[] args) {
        List<Integer> b=new ArrayList<>();
		int[] a= {1,3,-1,-3,5,3,6,7};
		for(int i=0;i<a.length-2;i++) {
			int max=0;
			for(int j=i;j<i+3;j++) {
				if(a[j]>max) {
					max=a[j];
				}
			}
			b.add(max);
			
		}
		System.out.println(b);
	}

}
