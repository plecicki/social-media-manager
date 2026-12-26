package com.socialmedia.feedservice.kafka;

import com.socialmedia.common.event.PostCreatedEvent;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class PostStore {

    private final Map<String, PostCreatedEvent> postsById = new ConcurrentHashMap<>();

    public void add(PostCreatedEvent event) {
        postsById.put(event.postId(), event);
    }

    public Collection<PostCreatedEvent> getAll() {
        return postsById.values();
    }
}
