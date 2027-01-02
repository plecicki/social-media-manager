package com.socialmedia.feedservice.kafka;

import com.socialmedia.common.event.PostCreatedEvent;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

class PostStoreTest {

    private final PostStore store = new PostStore();

    @Test
    void addAndGetAll() {
        PostCreatedEvent event = new PostCreatedEvent("p1", "alice", "hello", Instant.now());
        store.add(event);

        assertThat(store.getAll()).containsExactly(event);
    }

    @Test
    void getAllIsEmptyInitially() {
        assertThat(store.getAll()).isEmpty();
    }

    @Test
    void addOverwritesExistingPost() {
        PostCreatedEvent first = new PostCreatedEvent("p1", "alice", "first", Instant.now());
        PostCreatedEvent second = new PostCreatedEvent("p1", "alice", "second", Instant.now());
        store.add(first);
        store.add(second);

        assertThat(store.getAll()).containsExactly(second);
    }
}
