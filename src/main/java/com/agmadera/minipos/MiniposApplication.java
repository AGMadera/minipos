package com.agmadera.minipos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
public class MiniposApplication {

	public static void main(String[] args) {
		SpringApplication.run(MiniposApplication.class, args);
	}

}
