package com.wroqet.coder;

import org.springframework.boot.SpringApplication;

public class TestCoderApplication {

	public static void main(String[] args) {
		SpringApplication.from(CodeIngestionServiceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
