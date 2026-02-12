package com.arrayspractice;

public class Array28 {
// reversing an array 
	public static void main(String[] args) {
		int[] a= {1,2,3,4,5};
		int[] b=new int[a.length];
		for(int i=0;i<a.length;i++) {
			b[i]=a[a.length-1-i];
		}
		for(int e:b) {
			System.out.print(e+" ");
		}

	}

}
