package com.ng.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ng.service.LoanStrategy;

@Component("personal")
public class PersonalLoan implements LoanStrategy {

	@Value("${loan.personal.rate}")
	private double rate;
	
	@Override
	public double calculateInterest(double principal, int years) {
			return (principal * rate * years) / 100;
	}
	
	


}
