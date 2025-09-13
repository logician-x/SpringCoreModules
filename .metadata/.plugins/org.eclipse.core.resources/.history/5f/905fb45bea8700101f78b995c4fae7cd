package com.ng.beans;


import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ng.service.PaymentStrategy;

@Component("pservice")
public class PaymentService {
	
	@Autowired
	Map <String,PaymentStrategy> m=new HashMap<>();
	
                public double getPaymentFee(String type, double amount) {
                	
                	    if(type.isBlank() || type==null || !m.containsKey(type)) {
                	    	throw new IllegalArgumentException("invalid data");
                	    }
                	    else {
                	    	PaymentStrategy obj=m.get(type);
                        	return obj.calculateFee(amount);    	
                	    }
                	
                }

	
}
