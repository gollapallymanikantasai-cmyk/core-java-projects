package com.arrayspractice;

public class Pr8 {

	public static void main(String[] args) {
		int[] a= {1,2,1,3,1};
		for(int i=0;i<a.length-1;i++) {
			if(a[i]<a[i+1]) {
				int temp=a[i];
				a[i]=a[i+1];
				a[i+1]=a[i];
			}else {
				a[i]=0;
			}
		}
		
		for(int e:a) {
			System.out.print(e+" ");
		}

	}

}
