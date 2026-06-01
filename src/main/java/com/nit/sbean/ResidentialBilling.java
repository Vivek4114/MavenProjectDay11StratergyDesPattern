package com.nit.sbean;

import org.springframework.stereotype.Component;

@Component("residentialBill")
public class ResidentialBilling implements BillingStrategy {

	@Override
	public double calculateBill(double units) {
		if(units > 0)
		return units * 5;
		else 
			return 00;
	}

}
