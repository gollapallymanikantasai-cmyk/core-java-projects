package com.casestudy;

import java.util.Scanner;

public class Arrays {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] n=new int[3];
		float[] f=new float[3];
		double[] d=new double[3];
		char[] c=new char[3];
		boolean[] b=new boolean[3];
		byte[] by=new byte[3];
		short[] s=new short[3];
		long[] l=new long[3];
		String[] st=new String[3];
		
		for(int i=0;i<n.length;i++) {
			System.out.println("Enter an integer: ");
			n[i]=sc.nextInt();
			System.out.println("enter a float: ");
			f[i]=sc.nextFloat();
			System.out.println("enter a double : ");
			d[i]=sc.nextDouble();
			System.out.println("enter a char: ");
			c[i]=sc.next().charAt(0);
			System.out.println("enter a boolean: ");
			b[i]=sc.nextBoolean();
			System.out.println("enter a byte: ");
			by[i]=sc.nextByte();
			System.out.println("enter a short: ");
			s[i]=sc.nextShort();
			System.out.println("enter a long: ");
			l[i]=sc.nextLong();
			System.out.println("enter a string: ");
			st[i]=sc.next();
			
		}
		
		for(int i=0;i<n.length;i++) {
			System.out.print(by[i]);
			System.out.println();
			System.out.print(s[i]);
			System.out.println();
			System.out.print(n[i]);
			System.out.println();
			System.out.print(l[i]);
			System.out.println();
			System.out.print(f[i]);
			System.out.println();
			System.out.print(d[i]);
			System.out.println();
			System.out.print(c[i]);
			System.out.println();
			System.out.print(b[i]);
			System.out.println();
			System.out.print(st[i]);
		}
		

	}

}
