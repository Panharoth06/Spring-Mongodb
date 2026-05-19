package com.panharoth.mongodb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

@SpringBootApplication
//this configuration is optional
@EnableSpringDataWebSupport(
		pageSerializationMode = EnableSpringDataWebSupport
				.PageSerializationMode
				.VIA_DTO
)
public class MongodbApplication {

	public static void main(String[] args) {
		SpringApplication.run(MongodbApplication.class, args);
	}

}
