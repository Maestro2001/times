package com.br.fabricio.times;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class TimesApplication {

	public static void main(String[] args) {
		SpringApplication.run(TimesApplication.class, args);
	}



}
