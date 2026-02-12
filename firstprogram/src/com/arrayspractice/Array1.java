package com.arrayspractice;

import java.util.Scanner;

public class Array1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size: ");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.println("enter elements: ");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("enter 1 for odd, 2 for even: ");
		int n=sc.nextInt();
		switch(n) {
		case 1->{
			for(int i=0;i<arr.length;i++) {
				if(arr[i]%2!=0) {
					System.out.println(arr[i]+" ");
				}
			}
			
			
		}
		case 2->{
			for(int i=0;i<arr.length;i++) {
				if(arr[i]%2==0) {
					System.out.println(arr[i]+" ");
				}
			}
			
		}
		default-> System.out.println("Invalid number!!");
		}

	}

}
