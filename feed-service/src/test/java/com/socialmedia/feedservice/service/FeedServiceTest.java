package com.socialmedia.feedservice.service;

import com.socialmedia.common.event.PostCreatedEvent;
import com.socialmedia.feedservice.kafka.FollowStore;
import com.socialmedia.feedservice.kafka.PostStore;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class FeedServiceTest {

    private final PostStore postStore = new PostStore();
    private final FollowStore followStore = new FollowStore();
    private final FeedService feedService = new FeedService(postStore, followStore);

    @Test
    void returnsOnlyPostsFromFollowedAuthors() {
        followStore.addFollow("bob", "alice");

        Instant now = Instant.now();
        postStore.add(new PostCreatedEvent("p1", "alice", "alice post", now));
        postStore.add(new PostCreatedEvent("p2", "carol", "carol post", now));

        List<PostCreatedEvent> feed = feedService.getFeed("bob");

        assertThat(feed).extracting(PostCreatedEvent::authorId).containsExactly("alice");
    }

    @Test
    void sortsNewestFirst() {
        followStore.addFollow("bob", "alice");

        Instant now = Instant.now();
        postStore.add(new PostCreatedEvent("p1", "alice", "older", now));
        postStore.add(new PostCreatedEvent("p2", "alice", "newer", now.plusSeconds(1)));

        List<PostCreatedEvent> feed = feedService.getFeed("bob");

        assertThat(feed).extracting(PostCreatedEvent::postId).containsExactly("p2", "p1");
    }

    @Test
    void emptyFeedWhenUserFollowsNobody() {
        postStore.add(new PostCreatedEvent("p1", "alice", "post", Instant.now()));

        assertThat(feedService.getFeed("bob")).isEmpty();
    }

    @Test
    void emptyFeedWhenNoPosts() {
        followStore.addFollow("bob", "alice");

        assertThat(feedService.getFeed("bob")).isEmpty();
    }
}
