package org.piradi.project.ratetest.service;

import lombok.RequiredArgsConstructor;
import org.piradi.project.ratetest.mapper.PostMapper;
import org.piradi.project.ratetest.model.entity.Post;
import org.piradi.project.ratetest.model.request.PostRequest;
import org.piradi.project.ratetest.model.response.PostResponse;
import org.piradi.project.ratetest.repository.PostRepository;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;

    @CachePut(value = "post", key = "#result.id")
    public PostResponse createPost(PostRequest postRequest) {
        Post post = PostMapper.mapRequestToEntity(postRequest);
        post.setId(UUID.randomUUID().toString());
        postRepository.save(post);
        return PostMapper.mapEntityToResponse(post);
    }


    @Cacheable(value = "post", key = "#id")
    public PostResponse getPost(String id) {
        Post post = postRepository.findById(id).orElse(null);
        return PostMapper.mapEntityToResponse(post);
    }
// გაჩხრეკვა
}
