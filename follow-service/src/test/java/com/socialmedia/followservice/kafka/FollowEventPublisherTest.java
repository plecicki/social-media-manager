package com.socialmedia.followservice.kafka;

import com.socialmedia.common.Topics;
import com.socialmedia.common.event.FollowCreatedEvent;
import com.socialmedia.common.event.FollowRemovedEvent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import java.time.Instant;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class FollowEventPublisherTest {

    @Mock
    private KafkaTemplate<String, Object> kafkaTemplate;

    @InjectMocks
    private FollowEventPublisher publisher;

    @Test
    void publishesCreatedEventWithFolloweeIdAsKey() {
        FollowCreatedEvent event = new FollowCreatedEvent("bob", "alice", Instant.now());

        publisher.publish(event);

        verify(kafkaTemplate).send(Topics.FOLLOWS, "alice", event);
    }

    @Test
    void publishesRemovedEventWithFolloweeIdAsKey() {
        FollowRemovedEvent event = new FollowRemovedEvent("bob", "alice", Instant.now());

        publisher.publish(event);

        verify(kafkaTemplate).send(Topics.FOLLOWS, "alice", event);
    }
}
