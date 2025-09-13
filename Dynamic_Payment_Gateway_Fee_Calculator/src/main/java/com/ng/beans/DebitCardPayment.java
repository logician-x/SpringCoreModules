package com.ng.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ng.service.PaymentStrategy;
@Component("debit")
public class DebitCardPayment implements PaymentStrategy {

	@Value("${payment.debit.base}")
	private int base;
	
	@Value("${payment.debit.percentage}")
	private Double percentage;
	
	public double calculateFee(double amount) {
			
			return (amount*percentage)/100+base;
		
	}

}
