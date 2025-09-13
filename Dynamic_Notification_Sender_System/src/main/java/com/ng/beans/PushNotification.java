package com.ng.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ng.service.NotificationStrategy;

@Component("push")
public class PushNotification implements NotificationStrategy {

	
	@Value("${notification.push.cost}")
	private double cost;
	
	@Override
	public double send(String message) {
			System.out.println(message);
			return this.cost;
	}
	
	


}
