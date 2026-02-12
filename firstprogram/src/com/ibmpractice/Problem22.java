package com.ibmpractice;

import java.util.Scanner;

public class Problem22 {

	public static void main(String[] args) {
		int[] a= {1,2,3,1,5,4};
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
