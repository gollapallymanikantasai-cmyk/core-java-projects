package com.stringhandling;

import java.util.Scanner;

public class DuplicateWord {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[] a=s.split(" ");
		boolean[] b=new boolean[a.length];
		for(int i=0;i<a.length;i++) {
			if(b[i]){
				continue;
			}
			for(int j=0;j<a.length;j++) {
				if(i!=j&&a[i].equals(a[j])) {
					b[j]=true;
					System.out.print(a[i]+" ");

				}
			}
			
		}

	}

}
