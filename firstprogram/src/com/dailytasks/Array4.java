package com.dailytasks;

import java.util.Scanner;

public class Array4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] a= {2,7,11,15};
		int target=sc.nextInt();
		for(int i=0;i<a.length-1;i++) {
			if(a[i]==target) {
				System.out.println(a[i]);
				break;
			}
			for(int j=i+1;j<a.length;j++) {
				if(a[i]+a[j]==target) {
					System.out.println(a[i]+" + "+a[j]+" = "+target);
					break;
				}
			   
			}
		}

	}

}
