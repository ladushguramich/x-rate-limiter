//package org.piradi.project.ratetest.exception;
//
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//import org.springframework.web.client.HttpClientErrorException;
//
//@RestControllerAdvice
//public class RateLimiterExceptionHandler {
//
//    @ExceptionHandler(HttpClientErrorException.TooManyRequests.class)
//    public ResponseEntity<String> handleTooManyRequests() {
//        return ResponseEntity
//                .status(429)
//                .header("Retry-After", "60")
//                .body("Rate limit exceeded");
//    }
//
//}
