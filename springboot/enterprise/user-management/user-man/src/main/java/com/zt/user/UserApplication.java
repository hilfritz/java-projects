package com.zt.user;

import com.zt.user.config.ApplicationProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

//@EnableWebMvc
@SpringBootApplication
public class UserApplication implements CommandLineRunner {
	private final ApplicationProperty appConfig;

	@Autowired
	public UserApplication(ApplicationProperty appConfig) {
		this.appConfig = appConfig;
	}

	public static void main(String[] args) {
		SpringApplication.run(UserApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("application.properties: "+appConfig.toString());
	}
}
