package com.socialmedia.likeservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.LikeCreatedEvent;
import com.socialmedia.common.event.LikeRemovedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LikeEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publish(LikeCreatedEvent event) {
        kafkaTemplate.send(Topics.LIKES, event.postId(), event);
    }

    public void publish(LikeRemovedEvent event) {
        kafkaTemplate.send(Topics.LIKES, event.postId(), event);
    }
}
