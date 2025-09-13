package com.ng.beans;

import org.springframework.beans.factory.FactoryBean; 
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("engineFactory")
public class EngineFactory implements FactoryBean<IEngine> {

	@Value("${engine.type}")
	private String type;
	@Override
	public IEngine getObject() throws Exception {
			if(type.equalsIgnoreCase("petrol")) {
				return new PetrolEngine();
			}else if(type.equalsIgnoreCase("diesel")) {
				return new DieselEngine();
			}else if(type.equalsIgnoreCase("electric")) {
				return new ElectricEngine();
			}else {
				throw new IllegalArgumentException();
			}
	}

	@Override
	public Class<IEngine> getObjectType() {
			return IEngine.class;
	}

}
