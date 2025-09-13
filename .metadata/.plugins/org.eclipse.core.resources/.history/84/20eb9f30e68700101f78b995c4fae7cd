package com.ng.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ng.beans.PaymentService;
import com.ng.cnfs.AppConfig;

public class Main {

			public static void main(String[] args) {
						
					try(AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class)){
						
						PaymentService service = ctx.getBean(PaymentService.class);
						System.out.println("Credit Card Fee: "+service.getPaymentFee("credit", 1000)); 
						System.out.println("Debit Card Fee: "+service.getPaymentFee("debit",1000));
						System.out.println("UPI Fee: "+service.getPaymentFee("upi",1000)); 
					}
					catch(Exception e) {
						e.printStackTrace();
					}
				
			}
		
}
