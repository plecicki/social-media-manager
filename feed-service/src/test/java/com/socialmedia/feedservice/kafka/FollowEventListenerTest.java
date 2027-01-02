package com.socialmedia.feedservice.kafka;

import com.socialmedia.common.event.FollowCreatedEvent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class FollowEventListenerTest {

    @Mock
    private FollowStore followStore;

    @InjectMocks
    private FollowEventListener listener;

    @Test
    void onFollowCreatedAddsFollow() {
        FollowCreatedEvent event = new FollowCreatedEvent("bob", "alice", Instant.now());

        listener.onFollowCreated(event);

        verify(followStore).addFollow("bob", "alice");
    }
}
