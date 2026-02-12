package com.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Mobile{
	
     String model;
     String mname;
     double price;
	 public Mobile(String model, String mname, double price) {
		super();
		this.model = model;
		this.mname = mname;
		this.price = price;
	 }
	 @Override
	 public String toString() {
		return "Mobile [model=" + model + ", mname=" + mname + ", price=" + price + "]";
	 }
     
     
}

public class TestMobile {

	public static void main(String[] args) {
		
		List<Mobile> l=new ArrayList<>();
		Mobile m1=new Mobile("15 pro","i phone",150000.00);
		Mobile m2=new Mobile("s21","samsung",140000.00);
		Mobile m3=new Mobile("A9","oppo",15000.00);
		
		l.add(m1);
		l.add(m2);
		l.add(m3);
		Comparator<Mobile> c=(Mobile o1,Mobile o2)->{
			if(o1.price<o2.price) {
				return -1;
			}else if(o1.price>o2.price) {
				return 1;
			}else {
				return 0;
			}
		};
		
		Collections.sort(l, c);
		
		for(Mobile m:l) {
			System.out.println(m);
		}
		

	}

}
