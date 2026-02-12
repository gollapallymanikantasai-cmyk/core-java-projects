package com.dailytasks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Studentt implements Comparable<Studentt> {
	int id;
	String name;
	int marks;

	public Studentt(int id, String name, int marks) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
	}

	@Override
	public int compareTo(Studentt o) {
		if (this.id < o.id) {
			return -1;
		} else if (this.id > o.id) {
			return 1;
		} else {
			return 0;
		}
	}

}

public class SortingStudentObjects {

	public static void main(String[] args) {

		Studentt s1 = new Studentt(1, "mani", 100);
		Studentt s2 = new Studentt(3, "ajith", 99);

		Studentt s3 = new Studentt(2, "durga", 34);

		Studentt s4 = new Studentt(5, "adithya", 98);

		Studentt s5 = new Studentt(4, "praveen", 100);
		Studentt s6 = new Studentt(4, "praveen", 100);;

		List<Studentt> l = new ArrayList<>();
		l.add(s1);
		l.add(s2);
		l.add(s3);
		l.add(s4);
		l.add(s5);
		l.add(s6);

		Collections.sort(l);
		Set<Studentt> s = new HashSet<>();
		for (int i = 0; i < l.size(); i++) {
			for (int j = i + 1; j < l.size(); j++) {
				if (l.get(i).id!=(l.get(j).id)) {
					s.add(l.get(i) );
				}
			}
		}
		System.out.println(s);

	}

}
