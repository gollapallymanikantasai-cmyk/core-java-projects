package com.casestudy;

import java.util.ArrayList;
import java.util.Collection;

public class Collection1 {

	public static void main(String[] args) {
		Collection<String> c=new ArrayList<>();
		c.add("sai");
		c.add("manikantasai");
		c.add("sai prudhvi");
		c.add("ShobaRani");
		c.add("NarendraChary");
		System.out.println(c.contains("sai"));
	}
}
