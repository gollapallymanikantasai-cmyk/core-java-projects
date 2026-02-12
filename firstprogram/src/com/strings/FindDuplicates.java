package com.strings;

public class FindDuplicates {

	public static void main(String[] args) {
		String name="manikantasai";
		boolean[] b=new boolean[name.length()];
		for(int i=0;i<name.length();i++) {
			if(b[i]) {
				continue;
			}
			int count=0;
			for(int j=i+1;j<name.length();j++) {
				if(name.charAt(i)==name.charAt(j)) {
					count++;
					b[j]=true;
				}
			}
			if(!b[i]) {
				System.out.print(name.charAt(i)+" ");
			}
		}

	}

}
