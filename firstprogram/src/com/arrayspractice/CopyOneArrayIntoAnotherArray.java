package com.arrayspractice;

public class CopyOneArrayIntoAnotherArray {

	public static void main(String[] args) {
		
		int[] a= {1,2,3,4,5,5,6,65};
		int []  b=new int[a.length];
		for(int i=0;i<a.length;i++) {
			b[i]=a[i];
		}
		for(int e:b) {
			System.out.println(e);
		}

	}

}
