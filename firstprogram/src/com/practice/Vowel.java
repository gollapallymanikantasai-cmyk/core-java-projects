package com.practice;

import java.util.Scanner;

public class Vowel {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a character to know whether it is vowel or consonent: ");
		char c=sc.next().charAt(0);
		switch(c) {
		case 'a'->System.out.println("vowel");
		case 'e'->System.out.println("vowel");
		case 'i'->System.out.println("vowel");
		case 'o'->System.out.println("vowel");
		case 'u'->System.out.println("vowel");
        default ->System.out.println("consonent");

		
		}
	}

}
