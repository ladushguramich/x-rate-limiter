package org.piradi.project.ratetest.configuration;


import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Refill;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class BucketConfig {

    @Bean //?
    public Bandwidth defaultLimit() {
        return Bandwidth.classic(1, Refill.intervally(1, Duration.ofMinutes(1)));
    }
}
