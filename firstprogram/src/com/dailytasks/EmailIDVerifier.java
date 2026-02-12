package com.dailytasks;

import java.util.Arrays;
import java.util.List;

public class EmailIDVerifier {

	public static void main(String[] args) {

		List<String> a = Arrays.asList("abc@gmail.com", "edf@gmail.com", "abc@gmail.com", "ghi12gmail.com",
				"ukl56@gmail.com", "xyz@gmail.com");
		boolean[] b = new boolean[a.size()];
		for (String e : a) {
			boolean status = false;
			if (e.contains("@") && e.contains(".")) {
				status = true;
			}
			if (!status) {
				System.out.println("Incorrect-EMail: " + e);
			}
		}

		for (int i = 0; i < a.size(); i++) {

			boolean status = false;
			for (int j = 0; j < a.size(); j++) {
				if (i != j && a.get(i) == a.get(j)) {
					status = true;
				}
			}
			if (status) {
				System.out.println("duplicate values " + a.get(i));
				break;
			}

		}
		System.out.print("uniques elementss: ");
		for (int i = 0; i < a.size(); i++) {
			int count = 0;

			for (int j = 0; j < a.size(); j++) {
				if (a.get(i) == a.get(j)) {
					count++;
				}
			}
			if (count == 1) {
				if (a.get(i).contains("@")) {
					System.out.print(a.get(i) + " ");
				}
			}
		}

	}

}
