package com.arrayspractice;

import java.util.HashSet;

public class Pr1 {

	public static void main(String[] args) {
		int[] a= {1,2,2,3,3,4,5,6,1};
		
		HashSet<Integer> n =new HashSet<Integer>();
		for(int i=0;i<a.length;i++) {
			n.add(a[i]);
		}
		for(int e:n) {
			System.out.print(e+" ");
		}
		
//		for(int  i=0;i<a.length;i++) {
//			boolean status=false;
//			for(int j=0;j<i;j++) {
//				if(a[i]==a[j]) {
//					status=true;
//				}
//			}
//			if(!status) {
//				System.out.print(a[i]+" ");
//			}
//		}

	}

}
