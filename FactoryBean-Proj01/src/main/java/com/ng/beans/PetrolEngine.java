package com.ng.beans;

import org.springframework.stereotype.Component;

@Component("petrol")
public class PetrolEngine implements IEngine {

	@Override
	public void startEngine() {
			System.out.println("petrol engine started");
	}

	@Override
	public void stopEngine() {
		System.out.println("petrol engine stopped");
	}


}
