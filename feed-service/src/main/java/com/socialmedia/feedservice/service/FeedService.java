package com.socialmedia.feedservice.service;

import com.socialmedia.common.event.PostCreatedEvent;
import com.socialmedia.feedservice.kafka.FollowStore;
import com.socialmedia.feedservice.kafka.PostStore;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class FeedService {

    private final PostStore postStore;
    private final FollowStore followStore;

    public List<PostCreatedEvent> getFeed(String userId) {
        Set<String> followees = followStore.getFollowees(userId);

        return postStore.getAll().stream()
                .filter(post -> followees.contains(post.authorId()))
                .sorted(Comparator.comparing(PostCreatedEvent::createdAt).reversed())
                .toList();
    }
}
