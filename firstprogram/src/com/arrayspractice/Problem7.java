package com.arrayspractice;

import java.util.HashSet;
import java.util.Set;

public class Problem7 {

	public static void main(String[] args) {
		int[] a= {1,2,3,3,4,5,6,5,8};
		for(int i=0;i<a.length;i++) {
			boolean status=false;
			for(int j=0;j<i;j++) {
				if(a[i]==a[j]) {
					status=true;
				}
			}
			if(!status) {
				System.out.print(a[i]+" ");
			}
		}
	}

}
