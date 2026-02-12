package com.dailytasks;

public class Employee {
	
	String employeename;
	boolean hasAccessCard;
	boolean biometricMatch;
	boolean isBlacklisted;
	boolean doorHasPower;
	
	Employee(String employeename,boolean hasAccessCard,boolean biometricMatch,boolean isBlacklisted,boolean doorHasPower){
		this.employeename=employeename;
		this.hasAccessCard=hasAccessCard;
		this.biometricMatch=biometricMatch;
		this.isBlacklisted=isBlacklisted;
		this.doorHasPower=doorHasPower;
	}

	public static void main(String[] args) {
        Employee e=new Employee("manikantasai",true,true,true,true);
        e.displayResult();
        System.out.println();
        Employee e1=new Employee("ajith",true,true,false,true);
        e1.displayResult();
        System.out.println();

        Employee e2=new Employee("praveen",true,true,true,false);
        e2.displayResult();
        System.out.println();

        Employee e3=new Employee("jashwanth",true,true,true,true);
        e3.displayResult();
        System.out.println();

        Employee e4=new Employee("krishna",false,true,true,true);
        e4.displayResult();

        
	}
	
	boolean canAccess() {
	
		return hasAccessCard & biometricMatch & isBlacklisted & doorHasPower;
	}
	
	void displayResult() {
		System.out.println("employee name: "+employeename);
		
		System.out.println("isAccessGranted: "+canAccess());
	}

}
