package com.rtz.rbmq;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RbmqApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(RbmqApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

	}
}
