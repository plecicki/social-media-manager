package com.socialmedia.common.logging;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;

import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;

class CorrelationIdRecordInterceptorTest {

    private final CorrelationIdRecordInterceptor interceptor = new CorrelationIdRecordInterceptor();

    @AfterEach
    void clearMdc() {
        MDC.clear();
    }

    @Test
    void readsCorrelationIdFromHeader() {
        ConsumerRecord<String, Object> record = new ConsumerRecord<>("posts", 0, 0L, "key", "value");
        record.headers().add(CorrelationId.KAFKA_HEADER, "corr-2".getBytes(StandardCharsets.UTF_8));

        interceptor.intercept(record, null);

        assertThat(MDC.get(CorrelationId.MDC_KEY)).isEqualTo("corr-2");
    }

    @Test
    void fallsBackToKafkaCoordinatesWhenHeaderIsMissing() {
        ConsumerRecord<String, Object> record = new ConsumerRecord<>("posts", 3, 42L, "key", "value");

        interceptor.intercept(record, null);

        assertThat(MDC.get(CorrelationId.MDC_KEY)).isEqualTo("kafka-posts-3-42");
    }

    @Test
    void clearsMdcAfterRecord() {
        ConsumerRecord<String, Object> record = new ConsumerRecord<>("posts", 0, 0L, "key", "value");
        record.headers().add(CorrelationId.KAFKA_HEADER, "corr-2".getBytes(StandardCharsets.UTF_8));

        interceptor.intercept(record, null);
        interceptor.afterRecord(record, null);

        assertThat(MDC.get(CorrelationId.MDC_KEY)).isNull();
    }
}
