package com.ng.beans;


import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ng.service.LoanStrategy;

@Component("lservice")
public class LoanService {
	
	@Autowired
	Map <String,LoanStrategy> m=new HashMap<>();
	
                public double getInterest(String type, double principal, int years) {
                	
                	    if(type.isBlank() || type==null || !m.containsKey(type)) {
                	    	throw new IllegalArgumentException("invalid data");
                	    }
                	    else {
                	    	LoanStrategy obj=m.get(type);
                        	return obj.calculateInterest(principal,years);    	
                	    }
                	
                }

	
}
