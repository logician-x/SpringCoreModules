package com.ng.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ng.beans.CarLoan;
import com.ng.beans.LoanService;
import com.ng.cnfs.AppConfig;

public class Main {

			public static void main(String[] args) {
						
					try(AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class)){
						
						LoanService service = ctx.getBean(LoanService.class);
						System.out.println("Home Loan Interest: "+service.getInterest("home",50000, 5)); 
						System.out.println("Car Loan Interest: "+service.getInterest("car",50000, 5));
						System.out.println("Personal Loan Interest:  "+service.getInterest("personal",50000, 5)); 
					}
					catch(Exception e) {
						e.printStackTrace();
					}
				
			}
		
}
