package com.langmethods;

import java.util.Scanner;


class Bankdetails {
    Accountnumber an;
	String accountholdersname;
	int balance;
	@Override
	public String toString() {
		return "Bankdetails [an=" + an + ", accountholdersname=" + accountholdersname + ", balance=" + balance + "]";
	}
	

}

class Accountnumber{
    Scanner sc=new Scanner(System.in);

	int accountnumber=123123156; 
}



public class Task3 {
	




	static Bankdetails Getdetails(Accountnumber a) {
    	Bankdetails b=new Bankdetails();
    	b.accountholdersname="mani";
    	b.balance=20000;
        b.an=a;
        
    	return b;
    }
    Scanner sc=new Scanner(System.in);
	


	public static void main(String[] args) {
		
        Task3 t=new Task3();
        Bankdetails b=new Bankdetails();
        System.out.println(Getdetails(null));
        
 
        

	}

}
