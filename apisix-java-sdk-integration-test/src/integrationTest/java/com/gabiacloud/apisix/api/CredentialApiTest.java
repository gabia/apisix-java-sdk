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
import com.gabiacloud.apisix.model.CredentialRequest;
import com.gabiacloud.apisix.plugin.BasicAuthPluginConfiguration;
import java.util.Map;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
final class CredentialApiTest {

    @Nested
    @DisplayName("[성공] Credential 생성")
    final class CreateCredential {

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
        @DisplayName("[성공] Credential 생성")
        void appliesCredential() {

            var basicAuthPlugin = BasicAuthPluginConfiguration.builder()
                    .username("test")
                    .password("test")
                    .build();
            var credential = CredentialRequest.builder()
                    .name("test-credential")
                    .plugin(basicAuthPlugin)
                    .desc("This is a test credential")
                    .label("env", "test")
                    .build();

            api.apply(consumer, "test-credential", credential);
        }
    }

    @Nested
    @DisplayName("[성공] ID로 Credential 조회")
    final class FindCredentialById {
        private static final String CONSUMER_NAME = "testuser";

        private ConsumerApi consumerApi;

        private CredentialApi api;

        private Consumer consumer;

        @BeforeEach
        void beforeEach(ConsumerApi consumerApi, CredentialApi api) {
            this.consumerApi = consumerApi;
            this.api = api;

            var request = ConsumerRequest.builder()
                    .username(CONSUMER_NAME)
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
            }
        }

        @Test
        @DisplayName("[성공] ID로 Credential 조회")
        void findsCredentialById() {

            var basicAuth = BasicAuthPluginConfiguration.builder()
                    .username("test")
                    .password("test")
                    .build();
            var credential = CredentialRequest.builder()
                    .name("test_credential")
                    .plugin(basicAuth)
                    .desc("This is a test credential")
                    .label("env", "test")
                    .build();

            api.apply(consumer, "test-credential", credential);
            var result = api.findById(consumer, "test-credential");

            assertEquals(credential.getName(), result.getName());
            assertEquals(credential.getDesc(), result.getDesc());
            assertEquals(credential.getLabels(), result.getLabels());

            var basicAuthActual = result.getPlugin("basic-auth", BasicAuthPluginConfiguration.class);
            assertNotNull(basicAuthActual);
            assertEquals(basicAuth.getUsername(), basicAuthActual.getUsername());
            assertEquals(basicAuth.getPassword(), basicAuthActual.getPassword());
        }
    }

    @Nested
    @DisplayName("[성공] 전체 Credential 조회")
    class FindAllCredentials {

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
        @DisplayName("[성공] 전체 Credential 조회")
        void findsAllCredentials() {

            var plugin1 = BasicAuthPluginConfiguration.builder()
                    .username("test1")
                    .password("test")
                    .build();
            var plugin2 = BasicAuthPluginConfiguration.builder()
                    .username("test2")
                    .password("test")
                    .build();
            var credential1 = CredentialRequest.builder()
                    .name("test-credential-1")
                    .plugin(plugin1)
                    .desc("This is a test credential 1")
                    .labels(Map.of("env", "test"))
                    .build();
            var credential2 = CredentialRequest.builder()
                    .name("test-credential-2")
                    .plugin(plugin2)
                    .desc("This is a test credential 2")
                    .labels(Map.of("env", "test"))
                    .build();

            api.apply(consumer, "test-credential-1", credential1);
            api.apply(consumer, "test-credential-2", credential2);

            var result = StreamSupport.stream(api.findAll(consumer).spliterator(), false)
                    .toList();
            assertEquals(2, result.size());
        }
    }

    @Nested
    @DisplayName("[성공] Credential 삭제")
    class DeleteCredential {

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

            var plugin = BasicAuthPluginConfiguration.builder()
                    .username("test")
                    .password("test")
                    .build();
            var credential = CredentialRequest.builder()
                    .name("test-credential")
                    .plugin(plugin)
                    .desc("This is a test credential")
                    .labels(Map.of("env", "test"))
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
        @DisplayName("[성공] Credential 삭제")
        void deletesCredential() {
            api.delete(consumer, "test-credential");
            assertNull(api.findById(consumer, "test-credential"));
        }
    }
}
