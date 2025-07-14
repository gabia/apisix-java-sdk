package com.gabia.cloud.apisix.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.fail;

import com.gabia.cloud.apisix.annotation.ApiSixTest;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.ConsumerRequest;
import com.gabia.cloud.apisix.plugin.CORSPluginConfiguration;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.util.Map;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
public class ConsumerApiClientTest {

    @Nested
    @DisplayName("[Success] Create Consumer")
    class CreateConsumer {

        private static ConsumerApiClient apiClient;

        private static final String username = "testuser";

        @AfterAll
        static void tearDown() {
            apiClient.delete(username);
        }

        @Test
        void test(ApiSixProperty property) {
            apiClient = new ConsumerApiClient(property);

            var corsPlugin = CORSPluginConfiguration.builder()
                    .allowOrigin("127.0.0.1")
                    .allowMethods("GET,POST,PUT,DELETE")
                    .allowHeaders("Content-Type,Authorization")
                    .exposeHeaders("X-Total-Count")
                    .maxAge(600)
                    .build();

            var consumer = ConsumerRequest.builder()
                    .username(username)
                    .desc("Test Consumer")
                    .plugin(corsPlugin.getName(), corsPlugin)
                    .labels(Map.of("env", "test"))
                    .build();

            try {
                apiClient.create(consumer);
            } catch (Exception e) {
                fail();
            }
        }
    }

    @Nested
    @DisplayName("[Success] Get Consumer by ID")
    class GetConsumerById {

        private static ConsumerApiClient apiClient;

        private static final String username = "testuser";

        @AfterAll
        static void tearDown() {
            apiClient.delete(username);
        }

        @Test
        void test(ApiSixProperty property) {
            apiClient = new ConsumerApiClient(property);

            var consumer = ConsumerRequest.builder().username(username).build();

            apiClient.create(consumer);

            var result = apiClient.getById(username);
            assertNotNull(result);
            assertEquals(username, result.getUsername());
        }
    }

    @Nested
    @DisplayName("[Failure] Get Consumer by Non-Existent ID")
    class GetConsumerByNonExistentId {
        private static ConsumerApiClient apiClient;
        private static final String nonExistentUsername = "nonexistentuser";

        @Test
        void test(ApiSixProperty property) {
            apiClient = new ConsumerApiClient(property);
            assertThrowsExactly(ApiSixException.class, () -> apiClient.getById(nonExistentUsername));
        }
    }

    @Nested
    @DisplayName("[Success] Get All Consumers")
    class GetAllConsumers {
        private static ConsumerApiClient apiClient;
        private static final String username1 = "testuser1";
        private static final String username2 = "testuser2";

        @AfterAll
        static void tearDown() {
            apiClient.delete(username1);
            apiClient.delete(username2);
        }

        @Test
        void test(ApiSixProperty property) {
            apiClient = new ConsumerApiClient(property);
            var consumer1 = ConsumerRequest.builder().username(username1).build();
            apiClient.create(consumer1);
            var consumer2 = ConsumerRequest.builder().username(username2).build();
            apiClient.create(consumer2);
            var result = apiClient.getAll();
            assertEquals(2, result.size());
        }
    }

    @Nested
    @DisplayName("[Success] Delete Consumer by ID")
    class DeleteConsumerById {
        private static ConsumerApiClient apiClient;
        private static final String username = "testuser";

        @Test
        void test(ApiSixProperty property) {
            apiClient = new ConsumerApiClient(property);
            var consumer = ConsumerRequest.builder().username(username).build();
            apiClient.create(consumer);
            apiClient.delete(username);
            assertThrowsExactly(ApiSixException.class, () -> apiClient.getById(username));
        }
    }
}
