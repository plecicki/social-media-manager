package com.socialmedia.feedservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PostCreatedEventListener {

    private final PostStore postStore;

    @KafkaListener(topics = Topics.POSTS)
    public void onPostCreated(PostCreatedEvent event) {
        log.info("Received PostCreatedEvent: postId={}, authorId={}", event.postId(), event.authorId());
        postStore.add(event);
        log.info("Stored post {} by {}", event.postId(), event.authorId());
    }
}
