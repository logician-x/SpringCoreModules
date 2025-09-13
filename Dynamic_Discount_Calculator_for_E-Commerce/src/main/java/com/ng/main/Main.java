package com.ng.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.ng.beans.TaxService;
import com.ng.cnfs.AppConfig;

public class Main {

			public static void main(String[] args) {
						
					try(AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class)){
						
						TaxService service = ctx.getBean(TaxService.class);
						System.out.println("Karnataka Tax:: "+service.getTax("karnataka", 10000));
						System.out.println("Maharashtra Tax: "+service.getTax("maharashtra", 10000));
						System.out.println("Delhi Tax:   "+service.getTax("delhi", 10000));
					}
					catch(Exception e) {
						e.printStackTrace();
					}
				
			}
		
}
