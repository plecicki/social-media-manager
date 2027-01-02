package com.socialmedia.postservice.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.socialmedia.common.Topics;
import com.socialmedia.common.event.PostCreatedEvent;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.kafka.KafkaContainer;
import org.testcontainers.utility.DockerImageName;

import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Testcontainers
class PostEventPublisherIntegrationTest {

    @Container
    static KafkaContainer kafka = new KafkaContainer(DockerImageName.parse("apache/kafka:3.7.0"))
            .waitingFor(Wait.forListeningPort());

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("socialmedia")
            .withUsername("socialmedia")
            .withPassword("socialmedia");

    @DynamicPropertySource
    static void overrideProps(DynamicPropertyRegistry registry) {
        registry.add("spring.kafka.bootstrap-servers", kafka::getBootstrapServers);
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private PostEventPublisher publisher;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void publishesPostCreatedEvent() throws Exception {
        PostCreatedEvent event = new PostCreatedEvent(
                UUID.randomUUID().toString(), "alice", "hello from test", Instant.now());

        publisher.publish(event);

        ConsumerRecord<String, String> record = consumeFromKafka();

        assertThat(record).isNotNull();
        assertThat(record.key()).isEqualTo("alice");

        PostCreatedEvent consumed = objectMapper.readValue(record.value(), PostCreatedEvent.class);
        assertThat(consumed.postId()).isEqualTo(event.postId());
        assertThat(consumed.authorId()).isEqualTo("alice");
        assertThat(consumed.content()).isEqualTo("hello from test");
    }

    private ConsumerRecord<String, String> consumeFromKafka() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, kafka.getBootstrapServers());
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "test-group-" + UUID.randomUUID());
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");

        try (KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props)) {
            consumer.subscribe(List.of(Topics.POSTS));
            for (int i = 0; i < 10; i++) {
                var records = consumer.poll(Duration.ofSeconds(1));
                var iterator = records.iterator();
                if (iterator.hasNext()) {
                    return iterator.next();
                }
            }
        }
        return null;
    }
}
