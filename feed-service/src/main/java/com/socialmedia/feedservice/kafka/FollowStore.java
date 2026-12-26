package com.socialmedia.feedservice.kafka;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class FollowStore {

    private final Map<String, Set<String>> followeesByFollower = new ConcurrentHashMap<>();

    public void addFollow(String followerId, String followeeId) {
        followeesByFollower
                .computeIfAbsent(followerId, k -> ConcurrentHashMap.newKeySet())
                .add(followeeId);
    }

    public Set<String> getFollowees(String followerId) {
        return followeesByFollower.getOrDefault(followerId, Set.of());
    }
}
