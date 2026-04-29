package com.arjun.dbbackup;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DbbackupApplication {

	public static void main(String[] args) {
		SpringApplication.run(DbbackupApplication.class, args);
	}

}
