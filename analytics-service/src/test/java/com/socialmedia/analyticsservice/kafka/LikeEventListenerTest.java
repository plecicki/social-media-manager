package com.socialmedia.analyticsservice.kafka;

import com.socialmedia.common.event.LikeCreatedEvent;
import com.socialmedia.common.event.LikeRemovedEvent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class LikeEventListenerTest {

    @Mock
    private LikeStore likeStore;

    @InjectMocks
    private LikeEventListener listener;

    @Test
    void onLikeCreatedIncrements() {
        LikeCreatedEvent event = new LikeCreatedEvent("l1", "p1", "bob", Instant.now());

        listener.onLikeCreated(event);

        verify(likeStore).increment("p1");
    }

    @Test
    void onLikeRemovedDecrements() {
        LikeRemovedEvent event = new LikeRemovedEvent("l1", "p1", "bob", Instant.now());

        listener.onLikeRemoved(event);

        verify(likeStore).decrement("p1");
    }
}
