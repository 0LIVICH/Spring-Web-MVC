package com.example.blog.service;

import com.example.blog.model.Post;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PostService {
    private final List<Post> posts = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public PostService() {
        // Добавляем несколько тестовых постов
        posts.add(new Post(idGenerator.getAndIncrement(), "Первый пост", "Это содержимое первого поста"));
        posts.add(new Post(idGenerator.getAndIncrement(), "Второй пост", "Это содержимое второго поста"));
    }

    public List<Post> all() {
        return new ArrayList<>(posts);
    }

    public Post getById(long id) {
        Optional<Post> post = posts.stream()
                .filter(p -> p.getId() == id)
                .findFirst();
        return post.orElse(null);
    }

    public Post save(Post post) {
        if (post.getId() == 0) {
            post.setId(idGenerator.getAndIncrement());
            post.setCreatedAt(LocalDateTime.now());
            posts.add(post);
        } else {
            Optional<Post> existingPost = posts.stream()
                    .filter(p -> p.getId() == post.getId())
                    .findFirst();
            if (existingPost.isPresent()) {
                Post existing = existingPost.get();
                existing.setTitle(post.getTitle());
                existing.setContent(post.getContent());
                return existing;
            } else {
                post.setCreatedAt(LocalDateTime.now());
                posts.add(post);
            }
        }
        return post;
    }

    public void removeById(long id) {
        posts.removeIf(post -> post.getId() == id);
    }
}
