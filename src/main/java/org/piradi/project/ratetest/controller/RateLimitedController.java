package org.piradi.project.ratetest.controller;

import lombok.RequiredArgsConstructor;
import org.piradi.project.ratetest.model.request.PostRequest;
import org.piradi.project.ratetest.model.response.PostResponse;
import org.piradi.project.ratetest.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/optopus")
@RequiredArgsConstructor
public class RateLimitedController {
    private final PostService postService;

    @PostMapping("/create-post")
    public ResponseEntity<PostResponse> post(@RequestHeader(value = "user-key", required = false) String value,
                                             @RequestHeader(value = "project-name", required = false) String projectName,
                                             @RequestBody PostRequest postRequest) {
        PostResponse response = postService.createPost(postRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @GetMapping("/get-post/{postId}")
    public ResponseEntity<PostResponse> getPost(@PathVariable String postId) {
        PostResponse response = postService.getPost(postId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
