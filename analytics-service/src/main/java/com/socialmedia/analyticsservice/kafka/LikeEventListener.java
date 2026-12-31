package com.socialmedia.analyticsservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.LikeCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LikeEventListener {

    private final LikeStore likeStore;

    @KafkaListener(topics = Topics.LIKES)
    public void onLikeCreated(LikeCreatedEvent event) {
        likeStore.increment(event.postId());
        System.out.println("Like registered for post " + event.postId() + " by " + event.userId());
    }
}
