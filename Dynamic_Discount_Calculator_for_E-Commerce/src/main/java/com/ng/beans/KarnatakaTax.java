package com.ng.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ng.service.TaxStrategy;
@Component("karnataka")
public class KarnatakaTax implements TaxStrategy {


	@Value("${tax.karnataka.rate}")
	private double rate;
	@Override
	public double calculateTax(double amount) {
			return amount*rate/100;
	}

	

}
