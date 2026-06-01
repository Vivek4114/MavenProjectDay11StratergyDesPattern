package com.nit.sbean;

import org.springframework.stereotype.Component;

@Component("commercialBill")
public class CommercialBilling implements BillingStrategy {

	@Override
	public double calculateBill(double units) {
		 
		return units * 8;
	}

}
