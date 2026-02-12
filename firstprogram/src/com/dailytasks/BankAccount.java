package com.dailytasks;

public class BankAccount {
	
	int accountnumber;
	String holdername;
	double balance;
	String accounttype;
	
	BankAccount(){
		this(121,"Manikantasai",5000.00,"savings");
		
	}
    BankAccount(int accountnumber,String holdername){
    	    this(accountnumber, holdername, 5000.00,"savings");
    	   
    	    
    }
    BankAccount(int accountnumber,String holdername,double balance,String accounttype){
    	  
    	    this.accountnumber=accountnumber;
    	    this.holdername=holdername;
    	    this.balance=balance;
    	    this.accounttype=accounttype;
    }
    
    void showaccountdetails() {
    	System.out.println("accountnumber: "+accountnumber);
    	System.out.println("holdername: "+holdername);
    	System.out.println("account type: "+accounttype);
    	System.out.println("balance: "+balance);
    }
	public static void main(String[] args) {
		BankAccount b=new BankAccount();
		b.showaccountdetails();
		System.out.println("************************");
		BankAccount b1=new BankAccount(122,"mani");
		b1.showaccountdetails();
		System.out.println("************************");
		BankAccount b2=new BankAccount(123,"sai",100000.0,"Savings");
		b2.showaccountdetails();

	}

}
