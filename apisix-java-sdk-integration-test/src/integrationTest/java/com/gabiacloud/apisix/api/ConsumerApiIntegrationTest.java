/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.gabiacloud.apisix.annotation.ApiSixTest;
import com.gabiacloud.apisix.exception.ApiSixException;
import com.gabiacloud.apisix.model.Consumer;
import com.gabiacloud.apisix.model.ConsumerRequest;
import com.gabiacloud.apisix.plugin.CorsPluginConfiguration;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
public class ConsumerApiIntegrationTest {

    @Nested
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
            } catch (ApiSixException ignored) {
            }
        }

        @Test
        @DisplayName("[성공] Consumer 생성")
        void appliesConsumer() {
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
            } catch (ApiSixException ignored) {
                // Ignore if the consumer does not exist
            }
        }

        @Test
        @DisplayName("[성공] ID로 Consumer 조회")
        void findsConsumerById() {

            var result = api.findById(username);

            assertNotNull(result);
            assertEquals(username, result.getUsername());
        }
    }

    @Nested
    class FindConsumerByNonExistentId {
        private static final String nonExistentUsername = "nonexistentuser";

        private ConsumerApi api;

        @BeforeEach
        void beforeEach(ConsumerApi api) {
            this.api = api;
        }

        @Test
        @DisplayName("[실패] 존재하지 않는 ID면 null을 반환")
        void returnsNullWhenConsumerDoesNotExist() {
            assertNull(api.findById(nonExistentUsername));
        }
    }

    @Nested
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
                } catch (ApiSixException ignored) {
                }
            }
        }

        @Test
        @DisplayName("[성공] 전체 Consumer 조회")
        void findsAllConsumers() {
            var result =
                    StreamSupport.stream(api.findAll().spliterator(), false).toList();
            assertEquals(consumers.size(), result.size());
        }
    }

    @Nested
    class DeleteConsumerById {

        private ConsumerApi api;

        private Consumer consumer;

        @BeforeEach
        void beforeEach(ConsumerApi api) {
            this.api = api;

            consumer = api.apply(ConsumerRequest.builder().username("testuser").build());
        }

        @Test
        @DisplayName("[성공] ID로 Consumer 삭제")
        void deletesConsumerById() {
            api.delete(consumer);

            assertNull(api.findById(consumer));
        }
    }
}
