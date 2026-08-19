package com.online.ecommerce_app;

import org.springframework.boot.SpringApplication;

public class TestEcommerceAppApplication {

	public static void main(String[] args) {
		SpringApplication.from(EcommerceAppApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
