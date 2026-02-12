package com.whilee;

import java.util.Scanner;

public class MultiplicationOfaGivenNum {
//	6️⃣ Print the multiplication table of any number.

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int i=1;
		
		while(i<=n) {
//			System.out.println(n+" * "+i+" = "+n*i);
//			i++;
			int j=1;
			while(j<=10) {
				System.out.println(i+" * "+j+" = "+i*j);
				j++;
			}
			System.out.println("*************************");
			i++;
		}

	}

}
