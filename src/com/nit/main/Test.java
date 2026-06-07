package com.nit.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nit.sbean.CarServiceBillGenerator;

public class Test {
	public static void main(String[] args) {
		
		ApplicationContext context =
			    new ClassPathXmlApplicationContext("com/nit/config/applicationContext.xml");		
		CarServiceBillGenerator obj = context.getBean("bill",CarServiceBillGenerator.class);
		double result = obj.generateFinalBill();
		System.out.println("Recharge Bill: ₹" + result); 
		
	}

}
