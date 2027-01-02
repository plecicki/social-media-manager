package com.socialmedia.common.logging;

import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.header.Header;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;

import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;

class CorrelationIdProducerInterceptorTest {

    private final CorrelationIdProducerInterceptor interceptor = new CorrelationIdProducerInterceptor();

    @AfterEach
    void clearMdc() {
        MDC.clear();
    }

    @Test
    void addsCorrelationIdHeaderWhenMdcIsPresent() {
        MDC.put(CorrelationId.MDC_KEY, "corr-1");
        ProducerRecord<String, Object> record = new ProducerRecord<>("posts", "key", "value");

        ProducerRecord<String, Object> result = interceptor.onSend(record);

        Header header = result.headers().lastHeader(CorrelationId.KAFKA_HEADER);
        assertThat(header).isNotNull();
        assertThat(new String(header.value(), StandardCharsets.UTF_8)).isEqualTo("corr-1");
    }

    @Test
    void doesNotAddHeaderWhenMdcIsEmpty() {
        ProducerRecord<String, Object> record = new ProducerRecord<>("posts", "key", "value");

        ProducerRecord<String, Object> result = interceptor.onSend(record);

        assertThat(result.headers().lastHeader(CorrelationId.KAFKA_HEADER)).isNull();
    }
}
