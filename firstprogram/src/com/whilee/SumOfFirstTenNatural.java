package com.whilee;

import java.util.Scanner;

public class SumOfFirstTenNatural {
//	4️⃣ Find the sum of numbers from 1 to N (user input).

	public static void main(String[] args) {
		
	 Scanner sc=new Scanner(System.in);
	 int n=sc.nextInt();
	 int i=1;
	 int sum=0;
	 while(i<=n) {
		 sum+=i;
		 i++;
	 }
	 System.out.println(sum);
	}

}
