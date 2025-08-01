package org.piradi.project.ratetest.configuration;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@Getter @Setter
@ConfigurationProperties(prefix = "rate-limits")
public class RateLimitProperties {
    private List<RateLimitEndpoint> endpoints;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RateLimitEndpoint {
        private String path;
        private String method;
        private int capacity;
        private int refillTokens;
        private int durationSeconds;
    }
}
