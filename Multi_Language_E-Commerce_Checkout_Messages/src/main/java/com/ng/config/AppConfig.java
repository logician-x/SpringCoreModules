package com.ng.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

@Configuration
public class AppConfig {
	
			@Bean("messageSource")
			public ResourceBundleMessageSource createRBMS() {
						
					ResourceBundleMessageSource source = new ResourceBundleMessageSource();
					source.addBasenames("com/ng/commons/checkout");
					return source;
				
			}
	
}
