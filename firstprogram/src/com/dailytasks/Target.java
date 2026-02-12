package com.dailytasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Target {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Integer> l = new ArrayList<>();
		l.add(1);
		l.add(2);
		l.add(2);
		l.add(3);
		l.add(6);
		l.add(0);
		l.add(8);
		l.add(9);
		l.add(0);
		l.add(3);
		l.add(4);
		l.add(5);
		l.add(7);
		System.out.println("enter your target: ");
		int target = sc.nextInt();
		for(int i=0;i<l.size();i++) {
			for(int j=i+1;j<l.size();j++) {
				if(l.get(i)+l.get(j)==target) {
					System.out.println(l.get(i)+" "+l.get(j)+" = "+target);
				}
			}
		}
		
		}
		

	}


