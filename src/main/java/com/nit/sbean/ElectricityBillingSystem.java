package com.nit.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("ebs")
public class ElectricityBillingSystem {
	@Autowired
	@Qualifier("residentialBill")
	 BillingStrategy strategy;
	
	
	public void show(double units) {
		System.out.println(" Your Bill is : "+ strategy.calculateBill(units));
		
	}
	

}
