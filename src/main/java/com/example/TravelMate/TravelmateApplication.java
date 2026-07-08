package com.example.TravelMate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication(scanBasePackages = "com.example")
public class TravelmateApplication {

	public static void main(String[] args) {
		SpringApplication.run(TravelmateApplication.class, args);
	}

	@Bean
	public CommandLineRunner databaseCleanupRunner(JdbcTemplate jdbcTemplate) {
		return args -> {
			try {
				jdbcTemplate.execute("ALTER TABLE users DROP COLUMN roll_no");
				System.out.println("Successfully dropped residual column 'roll_no' from 'users' table.");
			} catch (Exception e) {
				System.out.println("Could not drop column 'roll_no' (it may already be removed or not exist): " + e.getMessage());
			}

			try {
				jdbcTemplate.execute("ALTER TABLE users_table MODIFY COLUMN role ENUM('ADMIN', 'GUIDE', 'TRAVELER')");
				System.out.println("Successfully updated 'role' enum column in 'users_table' to (ADMIN, GUIDE, TRAVELER).");
			} catch (Exception e) {
				System.out.println("Could not update 'role' enum in 'users_table': " + e.getMessage());
			}
		};
	}

}
