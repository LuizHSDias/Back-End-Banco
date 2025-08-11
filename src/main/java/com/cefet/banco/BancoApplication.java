package com.cefet.banco;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class BancoApplication {

	public static void main(String[] args) {
		SpringApplication.run(BancoApplication.class, args);

		    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	        String hash = encoder.encode("123456");
	        System.out.println(hash);
	}

	// ImagemDTO
	// SecurityConfig

}