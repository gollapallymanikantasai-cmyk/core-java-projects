package com.encapsulation;

public class TestEmployee {

	public static void main(String[] args) {
		
		StudentDataProtection s=new StudentDataProtection();
		s.setSid(1);
		s.setSname("mani");
		
		Employee e=new Employee();
		e.setEid(1);
		e.setEname("manikantasai");
		e.setPhone(9885409208l);
		
		System.out.println(e.getEid());
		System.out.println(e.getEname());
		System.out.println(e.getPhone());
		System.out.println(s.getSid());
		System.out.println(s.getSname());


	}

}
