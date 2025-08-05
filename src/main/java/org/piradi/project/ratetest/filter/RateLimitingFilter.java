package org.piradi.project.ratetest.filter;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Refill;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.piradi.project.ratetest.service.RateLimiterService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;

@Component
@RequiredArgsConstructor
public class RateLimitingFilter extends OncePerRequestFilter {
    private final RateLimiterService rateLimiterService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String userKey = request.getHeader("user-key");
        String projectName = request.getHeader("project-name");
        String clientIp = request.getRemoteAddr();

        String method = request.getMethod();
        String path = request.getRequestURI();


        System.out.println("Request Header: " + userKey);
        System.out.println("Request Header: " + projectName);
        System.out.println("Request Method: " + method);
        System.out.println("Request Path: " + path);

        String keyPrefix = userKey != null && !userKey.isBlank()
                ? "user-key:" + userKey
                : "client-ip:" + clientIp;

        if (projectName != null && !projectName.isBlank()) {
            keyPrefix += ":" + projectName + ":";
        } else {
            keyPrefix += ":default-project:";
        }

        String rateKey = keyPrefix + ":" + method + ":" + path;

        Bandwidth bandwidth = rateLimiterService
                .getBandwidth(path, method)
                .orElse(Bandwidth.classic(10, Refill.intervally(10, Duration.ofSeconds(10))));

        if (rateLimiterService.isAllowed(rateKey, bandwidth)) {
            filterChain.doFilter(request, response);
        } else {
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            response.getWriter().write("--kutuma-kutu. rate limit exceeded {429}. kutuma-kutu--");
        }
        System.out.println(keyPrefix + path);
    }
}
