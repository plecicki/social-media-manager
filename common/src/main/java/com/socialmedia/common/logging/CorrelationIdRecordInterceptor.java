package com.socialmedia.common.logging;

import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.header.Header;
import org.slf4j.MDC;
import org.springframework.kafka.listener.RecordInterceptor;

import java.nio.charset.StandardCharsets;

public class CorrelationIdRecordInterceptor implements RecordInterceptor<String, Object> {

    @Override
    public ConsumerRecord<String, Object> intercept(ConsumerRecord<String, Object> record, Consumer<String, Object> consumer) {
        Header header = record.headers().lastHeader(CorrelationId.KAFKA_HEADER);
        String correlationId = header != null
                ? new String(header.value(), StandardCharsets.UTF_8)
                : "kafka-" + record.topic() + "-" + record.partition() + "-" + record.offset();
        MDC.put(CorrelationId.MDC_KEY, correlationId);
        return record;
    }

    @Override
    public void afterRecord(ConsumerRecord<String, Object> record, Consumer<String, Object> consumer) {
        MDC.remove(CorrelationId.MDC_KEY);
    }
}
