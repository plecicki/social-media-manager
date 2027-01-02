package com.socialmedia.notificationservice.kafka;

import com.socialmedia.common.event.PostCreatedEvent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PostCreatedEventListenerTest {

    @Mock
    private FollowerStore followerStore;

    @InjectMocks
    private PostCreatedEventListener listener;

    @Test
    void throwsOnPoisonMessage() {
        PostCreatedEvent event = new PostCreatedEvent("p1", "alice", "poison", Instant.now());

        assertThatThrownBy(() -> listener.onPostCreated(event))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Poison message!");
    }

    @Test
    void queriesFollowersForAuthor() {
        PostCreatedEvent event = new PostCreatedEvent("p1", "alice", "hello", Instant.now());
        when(followerStore.getFollowers("alice")).thenReturn(Set.of("bob"));

        listener.onPostCreated(event);

        verify(followerStore).getFollowers("alice");
    }

    @Test
    void doesNotThrowWhenNoFollowers() {
        PostCreatedEvent event = new PostCreatedEvent("p1", "alice", "hello", Instant.now());
        when(followerStore.getFollowers("alice")).thenReturn(Set.of());

        assertThatCode(() -> listener.onPostCreated(event)).doesNotThrowAnyException();
    }
}
