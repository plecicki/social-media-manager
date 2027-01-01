package com.socialmedia.notificationservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
@Slf4j
public class PostCreatedEventListener {

    private final FollowerStore followerStore;

    @KafkaListener(topics = Topics.POSTS)
    public void onPostCreated(PostCreatedEvent event) {
        log.info("Received PostCreatedEvent: postId={}, authorId={}", event.postId(), event.authorId());
        if ("poison".equals(event.content())) {
            throw new RuntimeException("Poison message!");
        }

        Set<String> followers = followerStore.getFollowers(event.authorId());

        if (followers.isEmpty()) {
            log.info("No followers for author {}, skipping notification", event.authorId());
            return;
        }

        followers.forEach(follower ->
                log.info("Notifying {} about post {} by {}", follower, event.postId(), event.authorId())
        );
    }
}
