package com.ng.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("vehicle")
public class Vehicle {
			
		@Autowired
		@Qualifier("engineFactory")
		private IEngine engine;
		
		public void journey(String onboard,String destination) {
			 engine.startEngine();
			 System.out.println("travelled from "+onboard+" to "+destination);
			 System.out.println("journey completed");
			 engine.stopEngine();
		}
}
