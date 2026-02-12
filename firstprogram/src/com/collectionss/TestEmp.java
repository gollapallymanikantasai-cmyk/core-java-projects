package com.collectionss;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TestEmp {

	public static void main(String[] args) {
		Employeee e1 = new Employeee(1, "mani", 20000.00);
		Employeee e2 = new Employeee(4, "ajith", 30000.00);

		Employeee e3 = new Employeee(2, "krishna", 40000.00);

		Employeee e4 = new Employeee(5, "shiva", 50000.00);

		Employeee e5 = new Employeee(3, "aditya", 60000.00);
		Employeee e6 = e5;


		Comparator<Employeee> c = new Comparator<>() {

			@Override
			public int compare(Employeee o1, Employeee o2) {
				if (o1.id < o2.id) {
					return -1;
				} else if (o1.id > o2.id) {
					return 1;
				} else {
					return 0;
				}
			}
		};
		
		List<Employeee> l=Arrays.asList(e1,e2,e3,e4,e5);
		Collections.sort(l,c);
		for(Employeee e:l) {
			System.out.println(e);
		}
		Set<Employeee> s=new HashSet<>();
		s.addAll(l);
		for(Employeee e:s) {
			System.out.println(e);
		}
		

	}

}
