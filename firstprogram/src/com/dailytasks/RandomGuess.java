package com.dailytasks;

import java.util.Random;
import java.util.Scanner;

public class RandomGuess {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Random r= new Random();
		int rm=r.nextInt((10)+1);
		for(int i=1;i<=3;i++) {
			System.out.println("enter your "+i+" guess from 1 to 10");
			int n=sc.nextInt();
			if(n==rm){
				System.out.println("you won ");
				break;
			}
			if(i==3 && n!=rm) {
					System.out.println("you lose");
				}
			}
		}
		

	}


