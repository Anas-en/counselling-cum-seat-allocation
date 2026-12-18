package com.anas.counsellingNew;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@EnableJpaAuditing
@EnableWebSecurity
@EnableTransactionManagement
@SpringBootApplication
public class CounsellingNewApplication {

	public static void main(String[] args) {
		SpringApplication.run(CounsellingNewApplication.class, args);
	}

}
