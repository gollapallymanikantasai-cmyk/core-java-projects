package com.collectionss;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		Student s1 = new Student(2, "mani", 100);
		Student s2 = new Student(4, "ajith", 100);

		Student s3 = new Student(3, "adithya", 100);

		Student s4 = new Student(1, "krishna", 100);

		List<Student> l = Arrays.asList(s1, s2, s3, s4);
		Collections.sort(l);
		for (Student e : l) {
			System.out.println(e);
		}

	}

}
