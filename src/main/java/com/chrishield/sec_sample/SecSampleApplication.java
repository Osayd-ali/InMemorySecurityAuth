package com.chrishield.sec_sample;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SecSampleApplication {

	// The users in this app are defined in-memory.
	// Their declaration can be found in the SecurityConfig class.

	public static void main(String[] args) {
		SpringApplication.run(SecSampleApplication.class, args);
	}

}
