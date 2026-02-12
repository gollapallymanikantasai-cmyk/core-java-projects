package com.dailytasks;

public class Pr1 {

	public static void main(String[] args) {
		String[] a = { "Tommy", "james", "praveen", "Ramesh", "harry Potter" };
		for (int i = 0; i < a.length; i++) {
			int count = 0;
			String s="";
			for (int j = 0; j < a[i].length(); j++) {
			if(j==0||a[i].charAt(j) !=a[i].charAt(j-1)) {
				s+=a[i].charAt(j);
				count++;
			}
			}
			System.out.println(s + " " + count);
		}

	}

}
