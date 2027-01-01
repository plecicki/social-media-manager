package com.socialmedia.notificationservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.FollowCreatedEvent;
import com.socialmedia.common.event.FollowRemovedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
@KafkaListener(topics = Topics.FOLLOWS)
public class FollowEventListener {

    private final FollowerStore followerStore;

    @KafkaHandler
    public void onFollowCreated(FollowCreatedEvent event) {
        log.info("Received FollowCreatedEvent: {} follows {}", event.followerId(), event.followeeId());
        followerStore.addFollower(event.followeeId(), event.followerId());
        log.info("Registered follow: {} follows {}", event.followerId(), event.followeeId());
    }

    @KafkaHandler
    public void onFollowRemoved(FollowRemovedEvent event) {
        log.info("Received FollowRemovedEvent: {} unfollows {}", event.followerId(), event.followeeId());
        followerStore.removeFollower(event.followeeId(), event.followerId());
        log.info("Removed follow: {} unfollows {}", event.followerId(), event.followeeId());
    }
}
