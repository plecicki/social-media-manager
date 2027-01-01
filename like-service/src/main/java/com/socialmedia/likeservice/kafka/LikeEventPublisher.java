package com.socialmedia.likeservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.LikeCreatedEvent;
import com.socialmedia.common.event.LikeRemovedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class LikeEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publish(LikeCreatedEvent event) {
        log.info("Publishing LikeCreatedEvent: likeId={}, postId={}, userId={} -> topic {}", event.likeId(), event.postId(), event.userId(), Topics.LIKES);
        kafkaTemplate.send(Topics.LIKES, event.postId(), event);
    }

    public void publish(LikeRemovedEvent event) {
        log.info("Publishing LikeRemovedEvent: likeId={}, postId={}, userId={} -> topic {}", event.likeId(), event.postId(), event.userId(), Topics.LIKES);
        kafkaTemplate.send(Topics.LIKES, event.postId(), event);
    }
}
