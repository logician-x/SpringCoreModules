package com.ng.main;


import java.util.Locale;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ng.config.AppConfig;

public class I18Test {

			public static void main(String[] args) {
						
						try(AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
								Scanner sc = new Scanner(System.in)){
								CheckoutService.displayProducts();
								System.out.println("enter the language code::");
								String lcode = sc.next();
								System.out.println("enter the country code::");
								String country_code = sc.next();
								System.out.println("enter the product:");
								String pname = sc.next();
								System.out.println("enter the price:");
								double price = sc.nextDouble();
								Locale local = new Locale(lcode,country_code);
								
								if(CheckoutService.order(pname, price)) {
										String success = ctx.getMessage("order.success.msg",null,"invalid success key",local);
										System.out.println(success);
								}else {
									String fail = ctx.getMessage("order.failure.msg",null,"invalid failure key",local);
									System.err.println(fail);
								}
							  							 
						}catch(Exception e) {
							e.printStackTrace();
						}
						
							
				
			}
	
}	
