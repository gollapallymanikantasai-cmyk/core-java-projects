package com.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortingWords {

	public static void main(String[] args) {
		String[] a = { "acb", "dfe", "xzy" };
        char[] c= new char[a.length];
        
		for (int i = 0; i < a.length; i++) {
			String s="";
			for (int j = 0; j < a[i].length(); j++) {
				c = a[i].toCharArray();
			}
			
			for(int k=0;k<c.length-1;k++) {
				if(c[k]>c[k+1]) {
					char temp=c[k];
					c[k]=c[k+1];
					c[k+1]=temp;
				}
			}
			for(int l=0;l<c.length;l++) {
				s+=c[l];
			}
			a[i]=s;
			
		}
		
		for(String e:a) {
			System.out.print(e+" ");
		}

	}
}
