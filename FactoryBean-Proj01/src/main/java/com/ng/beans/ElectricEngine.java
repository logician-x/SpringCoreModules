package com.ng.beans;

import org.springframework.stereotype.Component;

//@Component("electric")
public class ElectricEngine implements IEngine {

	@Override
	public void startEngine() {
			System.out.println("electric engine started");
	}

	@Override
	public void stopEngine() {
		System.out.println("electric engine stopped");
	}
}
