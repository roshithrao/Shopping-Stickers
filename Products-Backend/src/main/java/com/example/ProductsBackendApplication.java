package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
//import org.springframework.boot.autoconfigure.domain.EntityScan;
//import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@EnableJpaRepositories(basePackages = {})
//@EntityScan()
@EnableJpaAuditing(auditorAwareRef = "auditorAwareImpl")
public class ProductsBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductsBackendApplication.class, args);
	}

}
