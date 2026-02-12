package com.collectionss;

public class Mobile implements Comparable<Mobile> {

	int mid;
	String name;
	String model;

	public Mobile(int mid, String name, String model) {
		super();
		this.mid = mid;
		this.name = name;
		this.model = model;
	}

	@Override
	public int compareTo(Mobile o) {
	      return this.name.compareTo(o.name);
	}

	@Override
	public String toString() {
		return "Mobile [mid=" + mid + ", name=" + name + ", model=" + model + "]";
	}
	
	
	
}
