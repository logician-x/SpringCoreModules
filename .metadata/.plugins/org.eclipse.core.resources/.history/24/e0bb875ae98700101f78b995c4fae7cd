package com.ng.beans;


import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ng.service.DiscountStrategy;

@Component("pservice")
public class DiscountService {
	
	@Autowired
	Map <String,DiscountStrategy> m=new HashMap<>();
	
                public double getDiscount(String type, double amount){
                	
                	    if(type.isBlank() || type==null || !m.containsKey(type)) {
                	    	throw new IllegalArgumentException("invalid data");
                	    }
                	    else {
                	    	DiscountStrategy obj=m.get(type);
                        	return obj.calculateDiscount(amount);    	
                	    }
                	
                }

	
}
