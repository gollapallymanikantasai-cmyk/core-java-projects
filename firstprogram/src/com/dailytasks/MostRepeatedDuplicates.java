package com.dailytasks;

import java.util.ArrayList;
import java.util.List;

public class MostRepeatedDuplicates {

	public static void main(String[] args) {
		int[] a = { 1, 2, 2, 3, 4, 5, 3, 6, 7, 2 };
		List<Integer> mostrepeatvalue = new ArrayList<>();
		List<Integer> unique = new ArrayList<>();
		List<Integer> duplicates = new ArrayList<>();
		int max = 0;

		boolean[] b = new boolean[a.length];
		for (int i = 0; i < a.length; i++) {
			int count = 0;
			boolean status = false;
			if (b[i]) {
				continue;
			}
			for (int j = 0; j < a.length; j++) {
				if (i != j && a[i] == a[j]) {
					b[j] = true;
					status = true;

					count++;

				}}
				if (count > max) {
					max = count;
					mostrepeatvalue.add(a[i]);
				}
				if (count == 0) {
					unique.add(a[i]);
				}
				if (status) {
					duplicates.add(a[i]);
				}

			
			

		}
		System.out.println(duplicates);
		System.out.println(unique);
		System.out.println(mostrepeatvalue);

	}
}
