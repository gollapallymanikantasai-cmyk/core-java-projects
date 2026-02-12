package com.arrayspractice;

public class Array31 {

	public static void main(String[] args) {
		int[] a= {2,3,7,9};
		for(int i=0;i<a.length;i++) {
			for(int j=2;j<a.length;j++) {
				boolean status=true;
				for(int k=2;k<=j/2;k++) {
					if(j%k==0) {
						status=false;
					}
				}
				if(status) {
					if(j!=a[i]) {
						System.out.println(j);
						break;
					}
				}
			}
		}

	}

}
