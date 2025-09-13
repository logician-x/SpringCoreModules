package com.ng.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ng.beans.EmailNotification;
import com.ng.beans.NotificationService;
import com.ng.cnfs.AppConfig;

public class Main {

			public static void main(String[] args) {
						
					try(AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class)){
						
						NotificationService service = ctx.getBean(NotificationService.class);
						System.out.println("Sending Email: "+service.sendNotification("email","Order Shipped")); 
						System.out.println("Sending push "+service.sendNotification("push","Order Shipped"));
						System.out.println("Sending sms:  "+service.sendNotification("sms","Order Shipped")); 
					}
					catch(Exception e) {
						e.printStackTrace();
					}
				
			}
		
}
