package com.example.rewind;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RewindApplication {
	public static void main(String[] args) {
		SpringApplication.run(RewindApplication.class, args);
		System.out.println("Rewind Server is up and running.");
	}
}
