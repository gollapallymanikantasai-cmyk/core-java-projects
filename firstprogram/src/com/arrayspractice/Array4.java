package com.arrayspractice;

import java.util.Scanner;

public class Array4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter array size: ");
		int size=sc.nextInt();
		int[] a=new int[size];
		int even=0;
		int odd=0;
		System.out.println("enter numbers: ");
		for(int i=0;i<size;i++) {
			a[i]=sc.nextInt();
			if(a[i]%2==0) {
				even++;
			}else {
				odd++;
			}
		}
		System.out.println("even= "+even+ ", "+"odd= "+odd);
		
		

	}

}
