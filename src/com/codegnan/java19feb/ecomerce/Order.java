package com.codegnan.java19feb.ecomerce;

public class Order {
	private int orderId;
	private String orderData;
	private double orderAmount;
	
	public Order() {
		
	}
	
	
	public Order(int oId, String orderData, double orderAmount) {
		super();
		this.orderId = oId;
		this.orderData = orderData;
		this.orderAmount = orderAmount;
	}


	public int getoId() {
		return orderId;
	}


	public String getOrderData() {
		return orderData;
	}


	public double getOrderAmount() {
		return orderAmount;
	}


	public void setoId(int orderId) {
		this.orderId = orderId;
	}


	public void setOrderData(String orderData) {
		this.orderData = orderData;
	}


	public void setOrderAmount(double orderAmount) {
		this.orderAmount = orderAmount;
	}
	
	
}
