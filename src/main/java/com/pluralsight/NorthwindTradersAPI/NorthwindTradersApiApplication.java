package com.pluralsight.NorthwindTradersAPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class NorthwindTradersApiApplication {


	public static void main(String[] args) {
		SpringApplication.run(NorthwindTradersApiApplication.class, args);
	}

}
