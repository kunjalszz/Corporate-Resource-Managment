package com.example.CorporateResourceManagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
//import org.springframework.security.crypto.password.PasswordEncoder;


@SpringBootApplication
@EntityScan(basePackages = "com.example.CorporateResourceManagement.Entities")
@EnableJpaRepositories(basePackages = "com.example.CorporateResourceManagement.Repositories")
public class CorporateResourceManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(CorporateResourceManagementApplication.class, args);
	}
	


}
