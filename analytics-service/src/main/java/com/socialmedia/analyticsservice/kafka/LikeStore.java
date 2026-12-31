package com.socialmedia.analyticsservice.kafka;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class LikeStore {

    private final Map<String, Integer> likeCountByPost = new ConcurrentHashMap<>();

    public void increment(String postId) {
        likeCountByPost.merge(postId, 1, Integer::sum);
    }

    public void decrement(String postId) {
        likeCountByPost.computeIfPresent(postId, (k, count) -> Math.max(0, count - 1));
    }

    public int getCount(String postId) {
        return likeCountByPost.getOrDefault(postId, 0);
    }
}
