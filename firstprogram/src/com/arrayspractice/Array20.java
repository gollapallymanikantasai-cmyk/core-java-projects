package com.arrayspractice;

import java.util.Scanner;

public class Array20 {

	public static void main(String[] args) {
		int[] a1= {1,2,3,4,5};
		int[] a2= {6,7,8,9,10};
		int[] a3=new int[a1.length+a2.length];
		for(int i=0;i<a1.length;i++) {
			a3[i]=a1[i];
		}
		for(int i=0;i<a2.length;i++) {
			a3[i+a3.length/2]=a2[i];
		}
		for(int i=0;i<a3.length;i++) {
			System.out.print(a3[i]+" ");
		}



	}

}
