package com.gabia.cloud.apisix.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

import com.gabia.cloud.apisix.annotation.ApiSixTest;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Consumer;
import com.gabia.cloud.apisix.model.ConsumerRequest;
import com.gabia.cloud.apisix.plugin.CorsPluginConfiguration;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
public class ConsumerApiIntegrationTest {

    @Nested
    @DisplayName("[Success] Create Consumer")
    class CreateConsumer {

        private ConsumerApi api;

        private Consumer consumer;

        @BeforeEach
        void beforeEach(ConsumerApi api) {
            this.api = api;
        }

        @AfterEach
        void tearDown() {
            if (consumer == null) return;

            try {
                api.delete(consumer);
            } catch (NoSuchElementException | ApiSixException ignored) {
            }
        }

        @Test
        void test() {
            var corsPlugin = CorsPluginConfiguration.builder()
                    .allowOrigins("http://example.com,https://example.com")
                    .allowMethods("GET,POST,PUT,DELETE")
                    .allowHeaders("Content-Type,Authorization")
                    .exposeHeaders("X-Total-Count")
                    .maxAge(600)
                    .build();

            var request = ConsumerRequest.builder()
                    .username("testuser")
                    .desc("Test Consumer")
                    .plugin(corsPlugin)
                    .labels(Map.of("env", "test"))
                    .build();

            consumer = api.apply(request);
        }
    }

    @Nested
    @DisplayName("[Success] Find Consumer by ID")
    class FindConsumerById {

        private static final String username = "testuser";

        private ConsumerApi api;

        private Consumer consumer;

        @BeforeEach
        void beforeEach(ConsumerApi api) {
            this.api = api;

            consumer = api.apply(ConsumerRequest.builder().username("testuser").build());
        }

        @AfterEach
        void tearDown() {
            try {
                api.delete(consumer);
            } catch (NoSuchElementException | ApiSixException ignored) {
                // Ignore if the consumer does not exist
            }
        }

        @Test
        void test() {

            var result = api.findById(username);

            assertNotNull(result);
            assertEquals(username, result.getUsername());
        }
    }

    @Nested
    @DisplayName("[Failure] Get Consumer by Non-Existent ID")
    class FindConsumerByNonExistentId {
        private static final String nonExistentUsername = "nonexistentuser";

        private ConsumerApi api;

        @BeforeEach
        void beforeEach(ConsumerApi api) {
            this.api = api;
        }

        @Test
        void test() {
            assertThrowsExactly(NoSuchElementException.class, () -> api.findById(nonExistentUsername));
        }
    }

    @Nested
    @DisplayName("[Success] Find All Consumers")
    class FindAllConsumers {

        private ConsumerApi api;

        private final List<Consumer> consumers = new LinkedList<>();

        @BeforeEach
        void beforeEach(ConsumerApi api) {
            this.api = api;

            consumers.add(
                    api.apply(ConsumerRequest.builder().username("testuser1").build()));
            consumers.add(
                    api.apply(ConsumerRequest.builder().username("testuser2").build()));
            consumers.add(
                    api.apply(ConsumerRequest.builder().username("testuser3").build()));
        }

        @AfterEach
        void afterEach() {
            for (var consumer : consumers) {
                try {
                    api.delete(consumer);
                } catch (NoSuchElementException | ApiSixException ignored) {
                }
            }
        }

        @Test
        void test() {
            var result =
                    StreamSupport.stream(api.findAll().spliterator(), false).toList();
            assertEquals(consumers.size(), result.size());
        }
    }

    @Nested
    @DisplayName("[Success] Delete Consumer by ID")
    class DeleteConsumerById {

        private ConsumerApi api;

        private Consumer consumer;

        @BeforeEach
        void beforeEach(ConsumerApi api) {
            this.api = api;

            consumer = api.apply(ConsumerRequest.builder().username("testuser").build());
        }

        @Test
        void test() {
            api.delete(consumer);

            assertThrowsExactly(NoSuchElementException.class, () -> api.findById(consumer));
        }
    }
}
