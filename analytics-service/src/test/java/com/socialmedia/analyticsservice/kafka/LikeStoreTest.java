package com.socialmedia.analyticsservice.kafka;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LikeStoreTest {

    private final LikeStore store = new LikeStore();

    @Test
    void incrementAndGetCount() {
        store.increment("p1");
        store.increment("p1");
        store.increment("p1");

        assertThat(store.getCount("p1")).isEqualTo(3);
    }

    @Test
    void decrementDoesNotGoBelowZero() {
        store.decrement("p1");

        assertThat(store.getCount("p1")).isEqualTo(0);
    }

    @Test
    void incrementThenDecrement() {
        store.increment("p1");
        store.increment("p1");
        store.decrement("p1");

        assertThat(store.getCount("p1")).isEqualTo(1);
    }

    @Test
    void getCountForUnknownPostIsZero() {
        assertThat(store.getCount("unknown")).isZero();
    }
}
