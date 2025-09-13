package com.ng.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ng.service.PaymentStrategy;

@Component("upi")
public class UpiPayment implements PaymentStrategy {
	
	
	@Value("${payment.upi.base}")
	private Integer base;
	
	@Value("${payment.upi.percentage}")
	private Double percentage;
	
	

	public double calculateFee(double amount) {
		
		return (amount*percentage)/100+base;
	}

}
