package com.stringhandling;

import java.util.Scanner;

public class Str4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	    String s=sc.next();
	    for(int i=0;i<s.length();i++) {
	    	int count=1;
	    	String tem="";
	    	for(int j=0;j<i;j++) {
	    		if(s.charAt(i)==s.charAt(j)) {
	    			tem+=s.charAt(i);
	    			count++;
	    		}
	    		
	    	}
	    	System.out.println(tem +" = "+count);
	    }
		

	}

}
