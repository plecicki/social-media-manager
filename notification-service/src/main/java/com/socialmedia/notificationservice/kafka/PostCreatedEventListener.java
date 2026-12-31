package com.socialmedia.notificationservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class PostCreatedEventListener {

    private final FollowerStore followerStore;

    @KafkaListener(topics = Topics.POSTS)
    public void onPostCreated(PostCreatedEvent event) {
        if ("poison".equals(event.content())) {
            throw new RuntimeException("Poison message!");
        }

        Set<String> followers = followerStore.getFollowers(event.authorId());

        if (followers.isEmpty()) {
            System.out.println("No followers for author " + event.authorId() + ", skipping notification");
            return;
        }

        followers.forEach(follower ->
                System.out.println("Notifying " + follower + " about post " + event.postId() + " by " + event.authorId())
        );
    }
}
