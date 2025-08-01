package org.piradi.project.ratetest.mapper;

import org.piradi.project.ratetest.model.entity.Post;
import org.piradi.project.ratetest.model.request.PostRequest;
import org.piradi.project.ratetest.model.response.PostResponse;

public class PostMapper {
    private PostMapper() {
    }

    public static Post mapRequestToEntity(PostRequest post) {
        Post entity = new Post();

        entity.setTitle(post.getTitle());
        entity.setContent(post.getContent());
        entity.setAuthor(post.getAuthor());

        return entity;
    }

    public static PostResponse mapEntityToResponse(Post entity) {
        PostResponse response = new PostResponse();
        response.setAuthor(entity.getAuthor());
        response.setTitle(entity.getTitle());
        response.setContent(entity.getContent());
        response.setAuthor(entity.getAuthor());

        return response;
    }
}
