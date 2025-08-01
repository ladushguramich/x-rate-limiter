package org.piradi.project.ratetest.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;

@Data
@RedisHash("Post")
@AllArgsConstructor
@NoArgsConstructor
public class Post implements Serializable {
    @Id
    private String id;
    private String title;
    private String content;
    private String author;
}
