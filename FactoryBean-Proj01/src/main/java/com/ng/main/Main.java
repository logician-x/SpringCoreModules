package com.ng.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext; 
import com.ng.beans.Vehicle;
import com.ng.cnfs.AppConfig;

public class Main {

			public static void main(String[] args) {
						
					try(AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class)){
						
						 Vehicle vehicle = ctx.getBean(Vehicle.class);
						 vehicle.journey("mumbai", "delhi");
					}
					catch(Exception e) {
						e.printStackTrace();
					}
				
			}
		
}
