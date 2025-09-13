package com.ng.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ng.service.TaxStrategy;

@Component("delhi")
public class DelhiTax implements TaxStrategy {

	@Value("${tax.delhi.rate}")
	private double rate;
	@Override
	public double calculateTax(double amount) {
			return amount*rate/100;
	}

}
