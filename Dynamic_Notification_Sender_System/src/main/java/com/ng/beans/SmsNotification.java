package com.ng.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ng.service.NotificationStrategy;

@Component("sms")
public class SmsNotification implements NotificationStrategy {

	@Value("${notification.sms.cost}")
	private double cost;
	
	@Override
	public double send(String message) {
			System.out.print(message+"|");
			return this.cost;
	}
	
	
}
