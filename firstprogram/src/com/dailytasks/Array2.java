package com.dailytasks;

public class Array2 {

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5};
		int[] b= {6,7,8,9,10};
		int[] c=new int[a.length+b.length];
		for(int i=0;i<a.length;i++) {
			c[i]=a[i];
		}
		for(int i=0;i<b.length;i++) {
			c[i+b.length]=b[i];
		}
		for(int e: c) {
			System.out.print(e+" ");
		}

	}

}
