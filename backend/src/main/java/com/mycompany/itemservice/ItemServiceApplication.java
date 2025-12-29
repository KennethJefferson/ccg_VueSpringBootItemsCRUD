package com.mycompany.itemservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Item Service Application
 *
 * Main entry point for the Spring Boot application.
 * This application provides REST APIs for CRUD operations on Items.
 *
 * Technologies used:
 * - Spring Boot 3.2.2
 * - Spring Data JPA
 * - H2 Database (development)
 * - MySQL (production ready)
 * - Lombok
 *
 * @author Course Project
 * @version 1.0
 */
@SpringBootApplication
public class ItemServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ItemServiceApplication.class, args);
	}

}
