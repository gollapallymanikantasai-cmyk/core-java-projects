package com.arrayspractice;

public class Array17 {

	public static void main(String[] args) {
		int[] a= {10,20,30,40,50,60};
		for(int i=0;i<a.length-2;i++) {
			if(i==0) {
				System.out.print(a[i]+a[i+1]+" ");
				System.out.print(a[i]+a[i+2]+" ");
			}else {
				System.out.print(a[i]+a[i+2]+" ");
			}
			
		}
		System.out.print(a[a.length-1]+a[a.length-2]);
		

	}

}
