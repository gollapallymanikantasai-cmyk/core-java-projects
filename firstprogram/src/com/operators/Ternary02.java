package com.operators;

import java.util.Scanner;

public class Ternary02 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println(" enter name : ");
		String name=sc.next();
		System.out.println(" enter  name : ");
		String name1=sc.next();
		boolean s=name.equals(name1);
		boolean max=name.length()>name1.length()?true:false;
		System.out.println(s);
		System.out.println(max);

	}

}
