package com.arrayspractice;

public class Pr2 {

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5};
		int s=6;
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<i;j++) {
				if(a[i]+a[j]==s) {
					System.out.println(a[i]+" + "+a[j]+" = "+s);
				}
			}
		}

	}

}
