package com.codegnan.java19feb.ecomerce;

import java.util.Comparator;

public class IdComparator implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		int currentId = 0,othersId = 0;
		if(o1  instanceof Customer) {
			Customer currentCustomer = (Customer) o1;
			Customer otherCustomer = (Customer) o2;
			
			currentId = currentCustomer.getcId();
			othersId = otherCustomer.getcId();
			
		}else if(o1  instanceof Product) {
			Product currentProduct = (Product) o1;
			Product otherProduct = (Product) o2;
			
			currentId = currentProduct.getpId();
			othersId = otherProduct.getpId();
			
		}else if(o1  instanceof Order) {
			Order currentOrder = (Order) o1;
			Order otherOrder = (Order) o2;
			
			currentId = currentOrder.getoId();
			othersId = otherOrder.getoId();
			
		}
		
		if(currentId>othersId) {
			return 1;
		}else if(currentId<othersId) {
			return -1;
		}
		return 0;
	}

}
