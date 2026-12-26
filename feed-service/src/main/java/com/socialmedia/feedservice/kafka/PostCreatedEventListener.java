package com.socialmedia.feedservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PostCreatedEventListener {

    private final PostStore postStore;

    @KafkaListener(topics = Topics.POSTS)
    public void onPostCreated(PostCreatedEvent event) {
        postStore.add(event);
        System.out.println("Stored post " + event.postId() + " by " + event.authorId());
    }
}
