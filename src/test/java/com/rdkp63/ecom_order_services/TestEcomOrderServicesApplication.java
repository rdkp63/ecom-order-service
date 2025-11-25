package com.rdkp63.ecom_order_services;

import org.springframework.boot.SpringApplication;

public class TestEcomOrderServicesApplication {

	public static void main(String[] args) {
		SpringApplication.from(EcomOrderServicesApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
