package com.cultiv;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;


@SpringBootApplication
public class Cultiv8Application extends SpringBootServletInitializer
{
	
	
	@Override  
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application)   
	{  
	return application.sources(Cultiv8Application.class);
	}  
	
  

	public static void main(String[] args) {
		SpringApplication.run(Cultiv8Application.class, args);
	}

}
