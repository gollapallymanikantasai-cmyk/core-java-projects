package com.collectionss;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestBike {

	public static void main(String[] args) {
		
		Bike b1=new Bike(1,"xpulse","210cc");
		Bike b2=new Bike(5,"classic","350cc");
		Bike b3=new Bike(4,"r15","155cc");
		Bike b4=new Bike(3,"activa","125cc");
		Bike b5=new Bike(2,"gt","650cc");
		
		List<Bike> bi=Arrays.asList(b1,b2,b3,b4,b5);
		
		Comparator<Bike> b=new Comparator<>() {
			@Override
			public int compare(Bike o1, Bike o2) {
				if(o1.bid<o2.bid) {
					return -1;
				}else if(o1.bid>o2.bid) {
					return 1;
				}else {
					return 0;
				}
			}
		};
		Collections.sort(bi,b);
		System.out.println(bi);

	}

}
