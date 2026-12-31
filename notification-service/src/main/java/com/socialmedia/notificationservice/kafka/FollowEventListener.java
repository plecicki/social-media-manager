package com.socialmedia.notificationservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.FollowCreatedEvent;
import com.socialmedia.common.event.FollowRemovedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@KafkaListener(topics = Topics.FOLLOWS)
public class FollowEventListener {

    private final FollowerStore followerStore;

    @KafkaHandler
    public void onFollowCreated(FollowCreatedEvent event) {
        followerStore.addFollower(event.followeeId(), event.followerId());
        System.out.println("Registered follow: " + event.followerId() + " follows " + event.followeeId());
    }

    @KafkaHandler
    public void onFollowRemoved(FollowRemovedEvent event) {
        followerStore.removeFollower(event.followeeId(), event.followerId());
        System.out.println("Removed follow: " + event.followerId() + " unfollows " + event.followeeId());
    }
}
