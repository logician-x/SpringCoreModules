package com.ng.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ng.service.NotificationStrategy;
@Component("email")
public class EmailNotification implements NotificationStrategy {

	
	@Value("${notification.email.cost}")
	private double cost;
	
	@Override
	public double send(String message) {
			System.out.println(message);
			return this.cost;
	}
	
	
	
}
