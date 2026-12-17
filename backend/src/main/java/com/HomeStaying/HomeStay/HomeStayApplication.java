package com.HomeStaying.HomeStay;

import com.HomeStaying.HomeStay.utils.JwtProperties;
import org.apache.catalina.core.ApplicationContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@EnableConfigurationProperties(JwtProperties.class)
@SpringBootApplication
public class HomeStayApplication {

	public static void main(String[] args) {

        SpringApplication.run(HomeStayApplication.class, args);
	}

}
