package com.socialmedia.notificationservice.kafka;

import com.socialmedia.common.event.FollowCreatedEvent;
import com.socialmedia.common.event.FollowRemovedEvent;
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
    private FollowerStore followerStore;

    @InjectMocks
    private FollowEventListener listener;

    @Test
    void onFollowCreatedAddsFollower() {
        FollowCreatedEvent event = new FollowCreatedEvent("bob", "alice", Instant.now());

        listener.onFollowCreated(event);

        verify(followerStore).addFollower("alice", "bob");
    }

    @Test
    void onFollowRemovedRemovesFollower() {
        FollowRemovedEvent event = new FollowRemovedEvent("bob", "alice", Instant.now());

        listener.onFollowRemoved(event);

        verify(followerStore).removeFollower("alice", "bob");
    }
}
