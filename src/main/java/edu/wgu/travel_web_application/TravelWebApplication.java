package edu.wgu.travel_web_application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
public class TravelWebApplication {

	public static void main(String[] args) {
		SpringApplication.run(TravelWebApplication.class, args);
	}

}
