package com.vivek.springdatajpaquery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class SpringBootDataJpaQueryApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootDataJpaQueryApplication.class, args);
	}

}
