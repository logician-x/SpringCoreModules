package com.ng.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ng.beans.DiscountService;
import com.ng.cnfs.AppConfig;

public class Main {

			public static void main(String[] args) {
						
					try(AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class)){
						
						DiscountService service = ctx.getBean(DiscountService.class);
						System.out.println("Regular Discount: "+service.getDiscount("vip",2000));
						System.out.println("Premium Discount "+service.getDiscount("regular",2000));
						System.out.println("VIP Discount:  "+service.getDiscount("premium",2000));
					}
					catch(Exception e) {
						e.printStackTrace();
					}
				
			}
		
}
