package com.ng.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ng.service.PaymentStrategy;

@Component("credit")
public class CreditCardPayment implements PaymentStrategy {


	@Value("${payment.credit.base}")
	private Integer base;
	
	@Value("${payment.credit.percentage}")
	private Double percentage;
	
	public double calculateFee(double amount) {
		
		return (amount*percentage)/100+base;
	}

}
