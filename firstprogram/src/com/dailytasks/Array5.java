package com.dailytasks;

public class Array5 {

	public static void main(String[] args) {
		int[] a= {1,2,3,5};
		int large=0;
		int secLarge=0;
		for(int i=0;i<a.length;i++) {
			
			if(a[i]>large) {
				secLarge=large;
				large=a[i];
			}
			else if(a[i]>secLarge && a[i]!=large) {
				secLarge=a[i];
			}
		
		}
		
		System.out.println(secLarge);

	}

}
