package com.gabia.cloud.apisix.plugin;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.gabia.cloud.apisix.annotation.ApiSixTest;
import com.gabia.cloud.apisix.api.ConsumerApi;
import com.gabia.cloud.apisix.api.CredentialApi;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Consumer;
import com.gabia.cloud.apisix.model.ConsumerRequest;
import com.gabia.cloud.apisix.model.CredentialRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
final class KeyAuthPluginConfigurationTest {

    @Nested
    final class CreateKeyAuthCredential {

        private ConsumerApi consumerApi;

        private CredentialApi api;

        private Consumer consumer;

        @BeforeEach
        void beforeEach(ConsumerApi consumerApi, CredentialApi api) {
            this.consumerApi = consumerApi;
            this.api = api;

            var request = ConsumerRequest.builder()
                    .username("test_consumer")
                    .desc("This is a test consumer")
                    .label("env", "test")
                    .build();
            consumer = consumerApi.apply(request);
        }

        @AfterEach
        void afterEach() {
            try {
                consumerApi.delete(consumer);
            } catch (ApiSixException ignored) {
                // Ignore exception during cleanup
            }
        }

        @Test
        @DisplayName("[성공] key-auth Credential 생성")
        void appliesKeyAuthCredential() {

            var keyAuthPlugin =
                    KeyAuthPluginConfiguration.builder().key("test-key").build();
            var credential = CredentialRequest.builder()
                    .name("test-credential")
                    .plugin(keyAuthPlugin)
                    .desc("This is a test credential")
                    .label("env", "test")
                    .build();

            api.apply(consumer, "test-credential", credential);
        }
    }

    @Nested
    final class FindKeyAuthCredentialById {

        private ConsumerApi consumerApi;

        private CredentialApi api;

        private Consumer consumer;

        @BeforeEach
        void beforeEach(ConsumerApi consumerApi, CredentialApi api) {
            this.consumerApi = consumerApi;
            this.api = api;

            var request = ConsumerRequest.builder()
                    .username("test_consumer")
                    .desc("This is a test consumer")
                    .label("env", "test")
                    .build();
            consumer = consumerApi.apply(request);
        }

        @AfterEach
        void afterEach() {
            try {
                consumerApi.delete(consumer);
            } catch (ApiSixException ignored) {
                // Ignore exception during cleanup
            }
        }

        @Test
        @DisplayName("[성공] ID로 key-auth Credential 조회")
        void findsKeyAuthCredentialById() {

            var keyAuth = KeyAuthPluginConfiguration.builder().key("test-key").build();
            var credential = CredentialRequest.builder()
                    .name("test_credential")
                    .plugin(keyAuth)
                    .desc("This is a test credential")
                    .label("env", "test")
                    .build();

            api.apply(consumer, "test-credential", credential);
            var result = api.findById(consumer, "test-credential");

            assertEquals(credential.getName(), result.getName());
            assertEquals(credential.getDesc(), result.getDesc());
            assertEquals(credential.getLabels(), result.getLabels());

            var keyAuthActual = result.getPlugin("key-auth", KeyAuthPluginConfiguration.class);
            assertNotNull(keyAuthActual);
            assertEquals(keyAuth.getKey(), keyAuthActual.getKey());
        }
    }

    @Nested
    final class DeleteKeyAuthCredential {

        private ConsumerApi consumerApi;

        private CredentialApi api;

        private Consumer consumer;

        @BeforeEach
        void beforeEach(ConsumerApi consumerApi, CredentialApi api) {
            this.consumerApi = consumerApi;
            this.api = api;

            var request = ConsumerRequest.builder()
                    .username("test_consumer")
                    .desc("This is a test consumer")
                    .label("env", "test")
                    .build();
            consumer = consumerApi.apply(request);

            var plugin = KeyAuthPluginConfiguration.builder().key("test-key").build();
            var credential = CredentialRequest.builder()
                    .name("test-credential")
                    .plugin(plugin)
                    .desc("This is a test credential")
                    .label("env", "test")
                    .build();

            api.apply(consumer, "test-credential", credential);
        }

        @AfterEach
        void afterEach() {
            try {
                consumerApi.delete(consumer);
            } catch (ApiSixException ignored) {
                // Ignore exception during cleanup
            }
        }

        @Test
        @DisplayName("[성공] key-auth Credential 삭제")
        void deletesKeyAuthCredential() {
            api.delete(consumer, "test-credential");
            assertNull(api.findById(consumer, "test-credential"));
        }
    }
}
