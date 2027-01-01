package com.socialmedia.analyticsservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.LikeCreatedEvent;
import com.socialmedia.common.event.LikeRemovedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
@KafkaListener(topics = Topics.LIKES)
public class LikeEventListener {

    private final LikeStore likeStore;

    @KafkaHandler
    public void onLikeCreated(LikeCreatedEvent event) {
        log.info("Received LikeCreatedEvent: likeId={}, postId={}, userId={}", event.likeId(), event.postId(), event.userId());
        likeStore.increment(event.postId());
        log.info("Like registered for post {} by {}", event.postId(), event.userId());
    }

    @KafkaHandler
    public void onLikeRemoved(LikeRemovedEvent event) {
        log.info("Received LikeRemovedEvent: likeId={}, postId={}, userId={}", event.likeId(), event.postId(), event.userId());
        likeStore.decrement(event.postId());
        log.info("Like removed for post {} by {}", event.postId(), event.userId());
    }
}