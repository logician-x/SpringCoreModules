package com.ng.cnfs;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("com.ng.beans")
@PropertySource(value="com/ng/common/engine.properties")
public class AppConfig {

}
