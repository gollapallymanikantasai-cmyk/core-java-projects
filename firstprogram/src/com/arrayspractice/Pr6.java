package com.arrayspractice;

public class Pr6 {

	public static void main(String[] args) {
		
		int[] a= {1,0,3,0,4};
		int count=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]==0) {
				count++;
			}
		}
		
		for(int i=0;i<count;i++) {
			System.out.print(0+" ");
		}
		for(int i=0;i<a.length;i++) {
			if(a[i]!=0) {
				System.out.print(a[i]+" ");
			}
		}

	}

}
