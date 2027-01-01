package com.socialmedia.postservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PostEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publish(PostCreatedEvent event) {
        log.info("Publishing PostCreatedEvent: postId={}, authorId={} -> topic {}", event.postId(), event.authorId(), Topics.POSTS);
        kafkaTemplate.send(Topics.POSTS, event.authorId(), event);
    }
}
