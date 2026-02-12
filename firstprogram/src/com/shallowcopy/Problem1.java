package com.shallowcopy;

//Add a new field age (an int) to the Person class.
//Now perform a shallow copy again and modify the age in the cloned object.
//Does it affect the original?

class Person implements Cloneable{
	int age;
	Person(int age){
		this.age=age; 
	}
	@Override
	protected Object clone() throws CloneNotSupportedException{
		return super.clone();
	}
}
public class Problem1 {
	

	public static void main(String[] args) throws CloneNotSupportedException{
		
		Person p=new Person(18);
		Person p1=(Person)p.clone();
		p1.age=19;
		System.out.println(p.age);
		System.out.println(p1.age);

	}

}
