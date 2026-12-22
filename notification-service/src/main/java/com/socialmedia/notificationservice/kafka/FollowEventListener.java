package com.socialmedia.notificationservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.FollowCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FollowEventListener {

    private final FollowerStore followerStore;

    @KafkaListener(topics = Topics.FOLLOWS)
    public void onFollowCreated(FollowCreatedEvent event) {
        followerStore.addFollower(event.followeeId(), event.followerId());
        System.out.println("Registered follow: " + event.followerId() + " follows " + event.followeeId());
    }
}
