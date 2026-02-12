package com.ibmpractice;


public class Problem29 {

	public static void main(String[] args) {
		int[] a={1,2,3,4,5};
		int[] b={6,7,8,9};
		int[] c=new int[a.length+b.length];
		for(int i=0;i<a.length;i++) {
			c[i]=a[i];
		}
		int index=0;
		for(int i=a.length;i<c.length;i++) {
			c[i]=b[index];
			index++;
		}
		for(int e:c) {
			System.out.print(e+" ");
		}

	}

}
