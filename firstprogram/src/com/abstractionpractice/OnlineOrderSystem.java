package com.abstractionpractice;

abstract class Order{
	
	Order(String customerName){
		this.customerName=customerName;
	}
	
	void print() {
		System.out.println("customer name: "+customerName);
	}
	abstract void calculateTotal();
	abstract void generateInvoice();
	String customerName;
}

interface Discountable{
	double applyDiscount(double amount);
}

class OnlineOrder extends Order implements Discountable{
	
	OnlineOrder(String customerName){
		super(customerName);
		
	}
	
	double itemPrice=2000;
	static double shippingCharge=150;
	double total=0;

	@Override
	public double applyDiscount(double amount) {
		
		return amount*0.10;
	}

	@Override
	void calculateTotal() {
	    total=itemPrice+shippingCharge-applyDiscount(itemPrice);
		System.out.println("total price: "+total);

	}

	@Override
	void generateInvoice() {
		print();
		System.out.println("itemPrice: "+itemPrice);
		System.out.println("shippingPrice: "+shippingCharge);
		System.out.println("discount: "+applyDiscount(itemPrice));
		calculateTotal();
	}
	
}

class StoreOrder extends Order implements Discountable{
	
	StoreOrder(String customerName){
		super(customerName);
	}
	double itemPrice=2500;
	double total=0;

	@Override
	public double applyDiscount(double amount) {
		return amount*0.05;
	}

	@Override
	void calculateTotal() {
		total=itemPrice-applyDiscount(itemPrice);
		System.out.println("total: "+total);
	}

	@Override
	void generateInvoice() {
		print();
		System.out.println("Item price: "+itemPrice);
		System.out.println("Total discount: "+applyDiscount(itemPrice));
		calculateTotal();	
	}
	
}

public class OnlineOrderSystem {
	private static String name="manikantasai";
	public static void main(String[] args) {
		OnlineOrder or=new OnlineOrder("manikantasai");
		or.generateInvoice();
		System.out.println("*******************");
		StoreOrder so=new StoreOrder("krishna");
		so.generateInvoice();

	}

}
