package com.codegnan.java19feb.ecomerce;

public class Customer {
//public class Customer implements Comparable{
	private int cId;
	private String cFirstName;
	private String cLastName;
	
	public Customer() {
		
	}
	public Customer(int cId, String cFirstName, String cLastName) {
		super();
		this.cId = cId;
		this.cFirstName = cFirstName;
		this.cLastName = cLastName;
	}
	public int getcId() {
		return cId;
	}
	public String getcFirstName() {
		return cFirstName;
	}
	public String getcLastName() {
		return cLastName;
	}
	public void setcId(int cId) {
		this.cId = cId;
	}
	public void setcFirstName(String cFirstName) {
		this.cFirstName = cFirstName;
	}
	public void setcLastName(String cLastName) {
		this.cLastName = cLastName;
	}
	/*@Override
	public int compareTo(Object o) {
		Customer currCustomer = this;
		Customer otherCustomer = (Customer) o;
		
		/*if(currCustomer.cId>otherCustomer.cId) {
			return 1;
		}else if(currCustomer.cId<otherCustomer.cId) {
			return -1;
		}
		return 0;
	}*/
	
	
	
}
