package com.ng.beans;


import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ng.service.TaxStrategy;

@Component("pservice")
public class TaxService {
	
	@Autowired
	Map <String,TaxStrategy> m=new HashMap<>();
	
                public double getTax(String state, double amount){
                	
                	    if(state.isBlank() || state==null || !m.containsKey(state)) {
                	    	throw new IllegalArgumentException("invalid data");
                	    }
                	    else {
                	    	TaxStrategy obj=m.get(state);
                        	return obj.calculateTax(amount);    	
                	    }
                	
                }

	
}
