package com.ng.beans;


import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ng.service.NotificationStrategy;

@Component("Nservice")
public class NotificationService {
	
	@Autowired
	Map <String,NotificationStrategy> m=new HashMap<>();
	
                public double sendNotification(String type, String message) {
                	
                	    if(type.isBlank() || type==null || !m.containsKey(type)) {
                	    	throw new IllegalArgumentException("invalid data");
                	    }
                	    else {
                	    	NotificationStrategy obj=m.get(type);
                        	return obj.send(message);    	
                	    }
                	
                }

	
}
