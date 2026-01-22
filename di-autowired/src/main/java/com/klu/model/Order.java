package com.klu.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Order {
	private int ordId;
	private String custName;
	private int qtty;
	@Autowired 
	private Product prod; 
	public Order()
	{
		this.ordId=77;
		this.custName="ssc";
		this.qtty=7;
	}
	public void disp()
	{
		System.out.println("The following r the ord det of cust=");
		System.out.println("ordId: "+ordId);
		System.out.println("custName: "+custName);
		System.out.println("quantity: "+qtty);
		System.out.println("prodId: "+prod.getProdId()); 
		System.out.println("prodName: "+prod.getProdName());
		System.out.println("prodPrice: "+prod.getProdprice());
		System.out.println("prodCategory: "+prod.getCatgory());
	}
	
}
