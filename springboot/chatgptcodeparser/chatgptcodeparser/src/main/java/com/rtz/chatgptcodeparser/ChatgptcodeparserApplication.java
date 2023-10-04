package com.rtz.chatgptcodeparser;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ChatgptcodeparserApplication implements CommandLineRunner {

	FileProcessorService fps;

	public ChatgptcodeparserApplication(FileProcessorService fps) {
		this.fps = fps;
	}

	public static void main(String[] args) {
		SpringApplication.run(ChatgptcodeparserApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		fps.processFolder();
	}
}
