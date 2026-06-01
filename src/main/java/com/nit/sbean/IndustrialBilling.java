package com.nit.sbean;

import org.springframework.stereotype.Component;

@Component("industrialBill")
public class IndustrialBilling implements BillingStrategy {

	@Override
	public double calculateBill(double units) {
		 
		return 10*units;
	}

}
