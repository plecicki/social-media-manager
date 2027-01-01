package com.socialmedia.followservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.FollowCreatedEvent;
import com.socialmedia.common.event.FollowRemovedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class FollowEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publish(FollowCreatedEvent event) {
        log.info("Publishing FollowCreatedEvent: {} follows {} -> topic {}", event.followerId(), event.followeeId(), Topics.FOLLOWS);
        kafkaTemplate.send(Topics.FOLLOWS, event.followeeId(), event);
    }

    public void publish(FollowRemovedEvent event) {
        log.info("Publishing FollowRemovedEvent: {} unfollows {} -> topic {}", event.followerId(), event.followeeId(), Topics.FOLLOWS);
        kafkaTemplate.send(Topics.FOLLOWS, event.followeeId(), event);
    }
}
