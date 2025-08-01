package org.piradi.project.ratetest.controller;

import lombok.RequiredArgsConstructor;
import org.piradi.project.ratetest.model.entity.Post;
import org.piradi.project.ratetest.model.request.PostRequest;
import org.piradi.project.ratetest.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/limit")
@RequiredArgsConstructor
public class RateLimitedController {
    private final PostService postService;

    @PostMapping("/post")
    public ResponseEntity<Post> post(@RequestHeader(value = "user-key", required = false) String value,
                                     @RequestBody PostRequest postRequest)
    {
        Post response =  postService.createPost(postRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @GetMapping("/get-post/{postId}")
    public ResponseEntity<Post> getPost(@PathVariable String postId) {
        Post response = postService.getPost(postId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
//        todo// added rate limiterservice //added and research redis db and redis cache//integration ratelimiterservice in post logics
