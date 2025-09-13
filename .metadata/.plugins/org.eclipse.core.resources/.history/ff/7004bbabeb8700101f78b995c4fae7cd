package com.ng.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ng.service.LoanStrategy;

@Component("home")
public class HomeLoan implements LoanStrategy {

	@Value("${loan.home.rate}")
	private double rate;
	
	@Override
	public double calculateInterest(double principal, int years) {
			return (principal * rate * years) / 100;
	}
	
	
}
