package org.piradi.project.ratetest.service;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Bucket4j;
import io.github.bucket4j.Refill;
import lombok.RequiredArgsConstructor;
import org.piradi.project.ratetest.configuration.RateLimitProperties;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class RateLimiterService {
    private final RateLimitProperties rateLimitProperties;
    private final Map<String, Bandwidth> bandwidthCache = new ConcurrentHashMap<>();
    private final Map<String, Bucket> bucketCache = new ConcurrentHashMap<>();


    public Optional<Bandwidth> getBandwidth(String path, String method) {
        String key = method + ":" + path;

        if (rateLimitProperties.getEndpoints() == null) {
            return Optional.empty();
        }

        if (bandwidthCache.containsKey(key)) {
            return Optional.of(bandwidthCache.get(key));
        }


        return rateLimitProperties.getEndpoints().stream()
                .filter(e -> path.startsWith(e.getPath()) && method.equalsIgnoreCase(e.getMethod()))
                .findFirst()
                .map(e -> {
                    Bandwidth bw = Bandwidth.classic(
                            e.getCapacity(),
                            Refill.intervally(e.getRefillTokens(), Duration.ofSeconds(e.getDurationSeconds()))
                    );
                    bandwidthCache.put(key, bw);
                    return bw;
                });

    }

    public boolean isAllowed(String rateKey, Bandwidth bandwidth) {
        Bucket bucket = bucketCache
                .computeIfAbsent(rateKey, k -> Bucket.builder()
                                .addLimit(bandwidth)
                                .build());

        return bucket.tryConsume(1);
    }
//
//    private Bucket newBucket(String key) {
//        return Bucket.builder()
//                .addLimit(bandwidth)
//                .build();
//    }
}
