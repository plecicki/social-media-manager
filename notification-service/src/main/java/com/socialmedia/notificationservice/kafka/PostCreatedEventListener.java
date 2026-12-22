package com.socialmedia.notificationservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.PostCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PostCreatedEventListener {

    @KafkaListener(topics = Topics.POSTS)
    public void onPostCreated(PostCreatedEvent event) {
        log.info("Received PostCreatedEvent: {}", event);
    }
}
