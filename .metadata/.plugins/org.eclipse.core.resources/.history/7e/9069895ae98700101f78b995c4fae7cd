package com.ng.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ng.service.DiscountStrategy;

@Component("vip")
public class VipDiscount implements DiscountStrategy {
	
	@Value("${discount.vip.flat}")
	private Integer flat;
	
	@Value("${discount.vip.percentage}")
	private Double percentage;
	@Override
	public double calculateDiscount(double amount) {
		return (amount*percentage)/100 + flat;
	}

}
