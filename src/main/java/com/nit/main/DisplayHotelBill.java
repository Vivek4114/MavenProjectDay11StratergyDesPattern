package com.nit.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbean.ElectricityBillingSystem;

public class DisplayHotelBill {
	public static void main(String[] args) {
		ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		ElectricityBillingSystem ebs = ctx.getBean("ebs", ElectricityBillingSystem.class);
		ebs.show(200);

	}

}
