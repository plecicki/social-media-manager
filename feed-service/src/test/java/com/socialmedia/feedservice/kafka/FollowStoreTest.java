package com.socialmedia.feedservice.kafka;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FollowStoreTest {

    private final FollowStore store = new FollowStore();

    @Test
    void addAndGetFollowees() {
        store.addFollow("bob", "alice");
        store.addFollow("bob", "carol");

        assertThat(store.getFollowees("bob")).containsExactlyInAnyOrder("alice", "carol");
    }

    @Test
    void getFolloweesForUnknownFollowerIsEmpty() {
        assertThat(store.getFollowees("nobody")).isEmpty();
    }

    @Test
    void addSameFolloweeTwiceDoesNotDuplicate() {
        store.addFollow("bob", "alice");
        store.addFollow("bob", "alice");

        assertThat(store.getFollowees("bob")).containsExactly("alice");
    }
}
