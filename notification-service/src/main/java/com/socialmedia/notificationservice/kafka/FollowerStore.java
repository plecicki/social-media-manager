package com.socialmedia.notificationservice.kafka;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class FollowerStore {

    private final Map<String, Set<String>> followersByFollowee = new ConcurrentHashMap<>();

    public void addFollower(String followeeId, String followerId) {
        followersByFollowee
                .computeIfAbsent(followeeId, k -> ConcurrentHashMap.newKeySet())
                .add(followerId);
    }

    public void removeFollower(String followeeId, String followerId) {
        Set<String> followers = followersByFollowee.get(followeeId);
        if (followers != null) {
            followers.remove(followerId);
        }
    }

    public Set<String> getFollowers(String followeeId) {
        return followersByFollowee.getOrDefault(followeeId, Set.of());
    }
}
