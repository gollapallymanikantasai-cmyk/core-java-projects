package com.constructors;

class Child extends Parent{
	
	Child(){
		super(33);
	}
	public static void main(String[] args) {
		
	}
}

class Parent {
	
	int id;
	String name;
	int age;
	
	Parent(int age){
		this(1,"manikantasai");
		this.age=age;
	}
	Parent(int id,String name){
		this(id,name,22);
		this.id=id;
		this.name=name;
	}
	Parent(int id,String name,int age){
		this.id=id;
		this.name=name;
		this.age=age;
	}
	

	public static void main(String[] args) {
		Parent p=new Parent(1,"mani");
		p.show();

	}
    void show() {
    	System.out.println("id: "+id);
    	System.out.println("name: "+name);
    	System.out.println("age: "+age);
    }
}
