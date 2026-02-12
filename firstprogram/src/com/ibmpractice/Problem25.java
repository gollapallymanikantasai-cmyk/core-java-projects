package com.ibmpractice;

import java.util.Scanner;

public class Problem25 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[] a=s.split(" ");
		int max=0;
		String maxi="";
		boolean status=false;
		for(int i=0;i<a.length;i++) {
			int count=0;
			for(int j=a[i].length()-1;j>=0;j--) {
				count++;
				if(count>max) {
					max=count;
					status=true;
					maxi=a[i];
				}
			}
			
		}
		if(status) {
			System.out.println(maxi);
		}
	}

}
