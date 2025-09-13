package com.ng.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ng.service.DiscountStrategy;
@Component("premium")
public class PremiumDiscount implements DiscountStrategy {

	@Value("${discount.premium.flat}")
	private Integer flat;
	
	@Value("${discount.premium.percentage}")
	private Double percentage;
	
	@Override
	public double calculateDiscount(double amount) {
		return (amount*percentage)/100 + flat;
	}

}
