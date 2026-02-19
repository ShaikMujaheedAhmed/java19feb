package com.codegnan.java19feb.ecomerce;

public class Product {
	private int pId;
	private String pName;
	private double pPrice;
	
	public Product() {
		
	}
	public Product(int pId,String pName, double pPrice) {
		this.pId = pId;
		this.pName = pName;
		this.pPrice = pPrice;
	}
	public int getpId() {
		return pId;
	}
	public String getpName() {
		return pName;
	}
	public double getpPrice() {
		return pPrice;
	}
	public void setpId(int pId) {
		this.pId = pId;
	}
	public void setpName(String pName) {
		this.pName = pName;
	}
	public void setpPrice(double pPrice) {
		this.pPrice = pPrice;
	}
	
	
	
}
