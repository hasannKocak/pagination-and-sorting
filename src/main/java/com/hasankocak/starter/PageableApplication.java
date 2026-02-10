package com.hasankocak.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@ComponentScan(basePackages = "com.hasankocak")
@EntityScan(basePackages = "com.hasankocak")
@EnableJpaRepositories(basePackages = "com.hasankocak")
@SpringBootApplication
public class PageableApplication {

	public static void main(String[] args) {
		SpringApplication.run(PageableApplication.class, args);
	}

}
