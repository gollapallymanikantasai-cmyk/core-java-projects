package com.patternpractice;

import java.util.Scanner;

public class Pattern7 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			if(n%2!=0) {
				for(int j=1;j<=n; j++) {
					if(j%2==0) {
						System.out.print(0);
					}
					else {
						System.out.print(1);
					}
				}
				System.out.println();
			}
			else {
				for(int j=1;j<=n;j++) {
					if(i%2==0) {
						if(j%2==0) {
							System.out.print(1);
						}
						else {
							System.out.print(0);	
							}
					}
					else if(i%2!=0){
						if(j%2==0) {
							System.out.print(0);
						}else {
							System.out.print(1);
					}
				}
				
			}
				System.out.println();

			}
			}
			
	}

}
