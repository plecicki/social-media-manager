package com.socialmedia.notificationservice.kafka;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FollowerStoreTest {

    private final FollowerStore store = new FollowerStore();

    @Test
    void addAndGetFollowers() {
        store.addFollower("alice", "bob");
        store.addFollower("alice", "carol");

        assertThat(store.getFollowers("alice")).containsExactlyInAnyOrder("bob", "carol");
    }

    @Test
    void removeFollower() {
        store.addFollower("alice", "bob");
        store.removeFollower("alice", "bob");

        assertThat(store.getFollowers("alice")).isEmpty();
    }

    @Test
    void getFollowersForUnknownFolloweeIsEmpty() {
        assertThat(store.getFollowers("nobody")).isEmpty();
    }

    @Test
    void addSameFollowerTwiceDoesNotDuplicate() {
        store.addFollower("alice", "bob");
        store.addFollower("alice", "bob");

        assertThat(store.getFollowers("alice")).containsExactly("bob");
    }

    @Test
    void removeNonExistentFollowerDoesNothing() {
        store.addFollower("alice", "bob");
        store.removeFollower("alice", "nobody");

        assertThat(store.getFollowers("alice")).containsExactly("bob");
    }

    @Test
    void removeFollowerFromUnknownFolloweeDoesNothing() {
        store.removeFollower("nobody", "bob");

        assertThat(store.getFollowers("nobody")).isEmpty();
    }
}
