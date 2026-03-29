package com.example.rewind;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RewindApplication {
	public static void main(String[] args) {
		SpringApplication.run(RewindApplication.class, args);
		Person person = new Person("John", "123");
		System.out.println("Person: " + person.getName() + ", Age: ");
	}
}
