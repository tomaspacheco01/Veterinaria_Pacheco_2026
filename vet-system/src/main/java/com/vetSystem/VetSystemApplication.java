package com.vetSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.converter.json.GsonBuilderUtils;

@SpringBootApplication
public class VetSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(VetSystemApplication.class, args);
	}

}
