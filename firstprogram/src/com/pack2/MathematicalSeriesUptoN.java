package com.pack2;

import java.util.Scanner;

public class MathematicalSeriesUptoN {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
	   int prev=1;
	    int pres=4;
	    int fut=0;
	    for(int i=1;i<=n;i++) {
	    	System.out.print(prev+" ");
	    	fut=pres+prev+pres;
	    	prev=pres;
	    	pres=fut;
	    	
	    }

	}

}
