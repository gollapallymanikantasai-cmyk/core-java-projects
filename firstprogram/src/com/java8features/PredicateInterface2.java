package com.java8features;

import java.util.function.Predicate;

class POJO{
	int id;
	String name;
	double marks;
	
	public POJO(int id, String name, double marks) {
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	
}

public class PredicateInterface2 {

	public static void main(String[] args) {
		
		Predicate<POJO> p=(n)->{
			if(n.marks>=90) {
				return true;
			}
			return false;
		};
		
		Predicate<POJO> p1=(n)->{
			if(n.name.contains("a")) {
				return true;
			}
			return false;
		};
		
		Predicate<POJO> p2=p1.and(p);
		
		POJO s=new POJO(1,"mani",99);
		POJO s1=new POJO(2,"sai",100);
		POJO s2=new POJO(3,"anjana",100);
		
		POJO[] a= {s,s1,s2};
		for(POJO e:a) {
			if(p2.test(e)) {
				System.out.println(e.id+" "+e.name+" "+e.marks);
			}
		}
		
	}

}
