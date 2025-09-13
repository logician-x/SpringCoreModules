package com.ng.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ng.service.DiscountStrategy;

@Component("regular")
public class RegularDiscount implements DiscountStrategy {

	@Value("${discount.regular.flat}")
	private Integer flat;
	
	@Value("${discount.regular.percentage}")
	private Double percentage;
	@Override
	public double calculateDiscount(double amount) {
		return (amount*percentage/100) + flat;
	}

}
