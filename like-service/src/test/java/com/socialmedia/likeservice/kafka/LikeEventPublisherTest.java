package com.socialmedia.likeservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.LikeCreatedEvent;
import com.socialmedia.common.event.LikeRemovedEvent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import java.time.Instant;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class LikeEventPublisherTest {

    @Mock
    private KafkaTemplate<String, Object> kafkaTemplate;

    @InjectMocks
    private LikeEventPublisher publisher;

    @Test
    void publishesCreatedEventWithPostIdAsKey() {
        LikeCreatedEvent event = new LikeCreatedEvent("l1", "p1", "bob", Instant.now());

        publisher.publish(event);

        verify(kafkaTemplate).send(Topics.LIKES, "p1", event);
    }

    @Test
    void publishesRemovedEventWithPostIdAsKey() {
        LikeRemovedEvent event = new LikeRemovedEvent("l1", "p1", "bob", Instant.now());

        publisher.publish(event);

        verify(kafkaTemplate).send(Topics.LIKES, "p1", event);
    }
}
