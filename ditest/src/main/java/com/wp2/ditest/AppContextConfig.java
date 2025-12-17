package com.wp2.ditest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = {"com.wp2.ditest"})
@PropertySource({"classpath:com/wp2/ditest/tv_params.properties"})
public class AppContextConfig {

	@Autowired
	@Qualifier("boss")
	private Speaker speaker;
	@Value("${lg.brand}")
	private String brand;
	@Value("${lg.price}")
	private int price;
	
	@Bean
	public TV lg() {
		TV tv = new LgTV2(speaker, brand, price);
		return tv;
	}
}
