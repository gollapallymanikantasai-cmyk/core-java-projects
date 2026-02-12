package com.allproblems;

import java.util.Scanner;

public class Pr1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		try {
			int n=sc.nextInt();
			if(n%2==0) {
				System.out.println("even");
			}else {
				System.out.println("odd");
			}
		}catch(Exception e) {
			System.out.println(e.toString());
		}finally {
			System.out.println("byee");
		}
		

	}

}
