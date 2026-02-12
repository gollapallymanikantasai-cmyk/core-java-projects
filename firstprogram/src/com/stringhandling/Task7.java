package com.stringhandling;

import java.util.Arrays;

public class Task7 {

	public static void main(String[] args) {

		String s = "listen silent enlist inlets cat act tac hello";
		String[] a = s.split(" ");
		String s1 = "";
		int wordsCount = 0;
		String vow = "";
		boolean[] b = new boolean[a.length];

		for (int i = 0; i < a.length; i++) {
			int words = 0;
			String v = "";
			if (b[i]) {
				continue;
			}
			for (int j = 0; j < a.length; j++) {
				if (a[i].length() == a[j].length()) {
					char[] c = a[i].toCharArray();
					char[] c1 = a[j].toCharArray();
					Arrays.sort(c);
					Arrays.sort(c1);
					if (Arrays.equals(c, c1)) {
				
						for (char ch : a[i].toCharArray()) {
							if ("aeiou".indexOf(ch) != -1 && v.indexOf(ch) == -1) {
								v += ch;
							}
						}
						words++;
						b[j] = true;
					}
				}
			}
			System.out.println(a[i] + " words: " + words + " vowels: " + v);
		}
	}

}
