package com.socialmedia.postservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PostEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publish(PostCreatedEvent event) {
        kafkaTemplate.send(Topics.POSTS, event.authorId(), event);
    }
}
