package com.socialmedia.analyticsservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.LikeCreatedEvent;
import com.socialmedia.common.event.LikeRemovedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@KafkaListener(topics = Topics.LIKES)
public class LikeEventListener {

    private final LikeStore likeStore;

    @KafkaHandler
    public void onLikeCreated(LikeCreatedEvent event) {
        likeStore.increment(event.postId());
        System.out.println("Like registered for post " + event.postId() + " by " + event.userId());
    }

    @KafkaHandler
    public void onLikeRemoved(LikeRemovedEvent event) {
        likeStore.decrement(event.postId());
        System.out.println("Like removed for post " + event.postId() + " by " + event.userId());
    }
}