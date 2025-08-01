package org.piradi.project.ratetest;

import org.piradi.project.ratetest.configuration.RateLimitProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(RateLimitProperties.class)
public class RateTestApplication {
	public static void main(String[] args) {
		SpringApplication.run(RateTestApplication.class, args);
	}
}
