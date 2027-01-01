package com.socialmedia.feedservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.FollowCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class FollowEventListener {

    private final FollowStore followStore;

    @KafkaListener(topics = Topics.FOLLOWS)
    public void onFollowCreated(FollowCreatedEvent event) {
        log.info("Received FollowCreatedEvent: {} follows {}", event.followerId(), event.followeeId());
        followStore.addFollow(event.followerId(), event.followeeId());
        log.info("Registered follow: {} follows {}", event.followerId(), event.followeeId());
    }
}
