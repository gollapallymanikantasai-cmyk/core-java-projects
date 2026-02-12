package com.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student implements Comparable<Student>{
	int sid;
	String sname;
	String scourse;
	
	Student(int sid,String sname,String scourse){
		this.sid=sid;
		this.sname=sname;
		this.scourse=scourse;
	}

	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", scourse=" + scourse + "]";
	}

	

	@Override
	public int compareTo(Student o) {
//		if(this.sid<o.sid) {
//			return -1;
//		}else if(this.sid>o.sid) {
//			return 1;
//		}else {
//			return 0;
//		}
		return this.sname.compareTo(o.sname);
	}
	
	 
}

public class TestStudent {

	public static void main(String[] args) {
		
		List<Student> l=new ArrayList<>();
		Student s1=new Student(3,"mani","jfs");
		Student s2=new Student(2,"krishna","jfs");
		Student s3=new Student(1,"ajith","jfs");
		Student s4=new Student(4,"sathwik","jfs");
		l.add(s1);
		l.add(s2);
		l.add(s3);
		l.add(s4);
		Collections.sort(l);
		for(Student s:l) {
			System.out.println(s);
		}
		

	}

}
