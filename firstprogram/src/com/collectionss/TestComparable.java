package com.collectionss;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employe implements Comparable<Employe>{
	
	int id;
	String name;
	double sal;
	Employe(int id,String name,double sal){
		this.id=id;
		this.name=name;
		this.sal=sal;
	}

	@Override
	public String toString() {
		return "Employe [id=" + id + ", name=" + name + ", sal=" + sal + "]";
	}

	@Override
	public int compareTo(Employe o) {
		if(this.id<o.id) {
			return -1;
		}else if(this.id>o.id) {
			return 1;
		}else {
			return 0;
		}
	}	
}

public class TestComparable {

	public static void main(String[] args) {
		
		List<Employe> l=new ArrayList<>();
		Employe e1=new Employe(2,"mani",20000);
		Employe e2=new Employe(3,"ajith",30000);
		Employe e3=new Employe(1,"krishna",40000);
		l.add(e1);
		l.add(e2);
		l.add(e3);
		Collections.sort(l);
		for(Employe e:l) {
			System.out.println(e);
		}
	}
}
