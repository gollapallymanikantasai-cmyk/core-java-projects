package com.ibmpractice;

import java.util.Scanner;

public class Problem11 {
	
	static void rev(int[] a,int start,int end) {
		
		for(int i=start;i<end;i++) {
			int temp=a[i];
			a[i]=a[end];
			a[end]=temp;
			end--;
		}
	}

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5};
		Scanner sc=new Scanner(System.in);
		int r=sc.nextInt();
		int start=0;
		int end=a.length-1;
		rev(a,start,r-1);
		rev(a,r,end);
		rev(a,start,end);
		for(int x:a) {
			System.out.print(x+" ");
		}

	}

}
