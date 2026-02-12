package com.arrayspractice;

import java.util.Scanner;

public class Array2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int[] arr=new int[size];
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++) {
			if(i==0) {
				arr[i]=arr[i]+arr[i+1];
			}
			if(i==arr.length-1) {
				arr[i]=arr[i]+arr[arr.length-2];
			}
			
			if(i==1 ) {
				arr[i]=arr[i-1]+arr[i+2];
			}
			if(i>1&&i<arr.length-2) {
				arr[i]=arr[i]+arr[i+2];
			}
			if(i==arr.length-2) {
				arr[i]=arr[i-1]+arr[arr.length-1];
			}
		}
		
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+ " ");
		}
     sc.close();
	}

}
