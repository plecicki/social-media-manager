package com.socialmedia.feedservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.FollowCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FollowEventListener {

    private final FollowStore followStore;

    @KafkaListener(topics = Topics.FOLLOWS)
    public void onFollowCreated(FollowCreatedEvent event) {
        followStore.addFollow(event.followerId(), event.followeeId());
        System.out.println("Registered follow: " + event.followerId() + " follows " + event.followeeId());
    }
}
