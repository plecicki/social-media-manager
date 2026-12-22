package com.socialmedia.followservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.FollowCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FollowEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publish(FollowCreatedEvent event) {
        kafkaTemplate.send(Topics.FOLLOWS, event.followeeId(), event);
    }
}
