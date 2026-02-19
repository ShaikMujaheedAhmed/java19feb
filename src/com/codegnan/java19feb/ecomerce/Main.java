package com.codegnan.java19feb.ecomerce;

import java.util.TreeSet;

public class Main {

	public static void main(String[] args) {
		Product product1 = new Product(1,"colgate", 80);
		Product product2 = new Product(2,"Tooth brush", 20);
		Product product3 = new Product(3,"grinder", 2000);
		Product product4 = new Product(4,"machine", 8000);
		Product product5 = new Product(5,"sunglasses", 800);
		
		Customer customer1 = new Customer(01,"Shaik","mujaheed");
		Customer customer2 = new Customer(02,"S","raju");
		Customer customer3 = new Customer(03,"T","venkat");
		Customer customer4 = new Customer(04,"m","Faisal");
		Customer customer5 = new Customer(05,"m","mohammed");
		
		
		TreeSet<Product> productsSet = new TreeSet<Product>(new IdComparator());
		productsSet.add(product1);
		productsSet.add(product2);
		productsSet.add(product3);
		productsSet.add(product4);
		productsSet.add(product5);
		
		for(Product obj : productsSet) {
			Product product  = (Product) obj;
			int pId = product.getpId();
			String pName = product.getpName();
			double pPrice = product.getpPrice();
			
			System.out.println("Product Id : "+pId);
			System.out.println("Product Name : "+pName);
			System.out.println("Product price : "+pPrice);
			System.out.println();
		}
		TreeSet<Customer> customersSet = new TreeSet<Customer>(new IdComparator());
		customersSet.add(customer1);
		customersSet.add(customer5);
		customersSet.add(customer3);
		customersSet.add(customer2);
		customersSet.add(customer4);
		
		for(Object obj : customersSet) {
			Customer customer = (Customer) obj;
			int cId = customer.getcId();
			String cFirstName = customer.getcFirstName();
			String cLastName = customer.getcLastName();
			
			System.out.println("Customer Id : "+cId);
			System.out.println("Customer First Name : "+cFirstName);
			System.out.println("Customer Last Name : "+cLastName);
			System.out.println();
		
		}
		
		
		

	}

}
