package com.gabia.cloud.apisix.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.fail;

import com.gabia.cloud.apisix.annotation.ApiSixTest;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.ConsumerRequest;
import com.gabia.cloud.apisix.model.CredentialRequest;
import com.gabia.cloud.apisix.plugin.BasicAuthPluginConfiguration;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.util.Map;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
public class CredentialApiClientTest {
    @Nested
    @DisplayName("[Success] Create Credential")
    class CreateCredential {
        private static final String CONSUMER_NAME = "testuser";
        private static ConsumerApiClient consumerApiClient;
        private static CredentialApiClient credentialApiClient;

        @AfterAll
        static void tearDown() {
            consumerApiClient.delete(CONSUMER_NAME);
        }

        @Test
        void test(ApiSixProperty property) {
            consumerApiClient = new ConsumerApiClient(property);
            credentialApiClient = new CredentialApiClient(property);
            var consumer = ConsumerRequest.builder()
                    .username(CONSUMER_NAME)
                    .desc("This is a test consumer")
                    .labels(Map.of("env", "test"))
                    .build();
            consumerApiClient.create(consumer);
            var basicAuthPlugin = BasicAuthPluginConfiguration.builder()
                    .username("test")
                    .password("test")
                    .build();
            var credential = CredentialRequest.builder()
                    .name("test-credential")
                    .plugin(basicAuthPlugin.getName(), basicAuthPlugin)
                    .desc("This is a test credential")
                    .labels(Map.of("env", "test"))
                    .build();
            try {
                credentialApiClient.apply(CONSUMER_NAME, "test-credential", credential);
            } catch (Exception e) {
                fail();
            }
        }
    }

    @Nested
    @DisplayName("[Success] Get Credential by ID")
    class GetCredentialById {
        private static final String CONSUMER_NAME = "testuser";
        private static ConsumerApiClient consumerApiClient;
        private static CredentialApiClient credentialApiClient;

        @AfterAll
        static void tearDown() {
            consumerApiClient.delete(CONSUMER_NAME);
        }

        @Test
        void test(ApiSixProperty property) {
            consumerApiClient = new ConsumerApiClient(property);
            credentialApiClient = new CredentialApiClient(property);
            var consumer = ConsumerRequest.builder()
                    .username(CONSUMER_NAME)
                    .desc("This is a test consumer")
                    .labels(Map.of("env", "test"))
                    .build();
            consumerApiClient.create(consumer);
            var basicAuthPlugin = BasicAuthPluginConfiguration.builder()
                    .username("test")
                    .password("test")
                    .build();
            var credential = CredentialRequest.builder()
                    .name("test-credential")
                    .plugin(basicAuthPlugin.getName(), basicAuthPlugin)
                    .desc("This is a test credential")
                    .labels(Map.of("env", "test"))
                    .build();
            credentialApiClient.apply(CONSUMER_NAME, "test-credential", credential);
            var result = credentialApiClient.getById(CONSUMER_NAME, "test-credential");
            assertEquals(credential.getName(), result.getName());
            assertEquals(credential.getDesc(), result.getDesc());
            assertEquals(credential.getLabels(), result.getLabels());
            assertNotNull(result.getPlugins().get(basicAuthPlugin.getName()));
            var pluginConfig = result.getPlugins().get(basicAuthPlugin.getName());
            assertEquals(
                    basicAuthPlugin.getUsername(), pluginConfig.get("username").asText());
            assertEquals(
                    basicAuthPlugin.getPassword(), pluginConfig.get("password").asText());
        }
    }

    @Nested
    @DisplayName("[Success] Get All Credentials")
    class GetAllCredentials {
        private static final String CONSUMER_NAME = "testuser";
        private static ConsumerApiClient consumerApiClient;
        private static CredentialApiClient credentialApiClient;

        @AfterAll
        static void tearDown() {
            consumerApiClient.delete(CONSUMER_NAME);
        }

        @Test
        void test(ApiSixProperty property) {
            consumerApiClient = new ConsumerApiClient(property);
            credentialApiClient = new CredentialApiClient(property);
            var consumer = ConsumerRequest.builder()
                    .username(CONSUMER_NAME)
                    .desc("This is a test consumer")
                    .labels(Map.of("env", "test"))
                    .build();
            consumerApiClient.create(consumer);
            var basicAuthPlugin = BasicAuthPluginConfiguration.builder()
                    .username("test")
                    .password("test")
                    .build();
            var credential1 = CredentialRequest.builder()
                    .name("test-credential-1")
                    .plugin(basicAuthPlugin.getName(), basicAuthPlugin)
                    .desc("This is a test credential 1")
                    .labels(Map.of("env", "test"))
                    .build();
            var credential2 = CredentialRequest.builder()
                    .name("test-credential-2")
                    .plugin(basicAuthPlugin.getName(), basicAuthPlugin)
                    .desc("This is a test credential 2")
                    .labels(Map.of("env", "test"))
                    .build();
            credentialApiClient.apply(CONSUMER_NAME, "test-credential-1", credential1);
            credentialApiClient.apply(CONSUMER_NAME, "test-credential-2", credential2);
            var result = credentialApiClient.getAll(CONSUMER_NAME);
            assertEquals(2, result.size());
        }
    }

    @Nested
    @DisplayName("[Success] Delete Credential")
    class DeleteCredential {
        private static final String CONSUMER_NAME = "testuser";
        private static ConsumerApiClient consumerApiClient;
        private static CredentialApiClient credentialApiClient;

        @AfterAll
        static void tearDown() {
            consumerApiClient.delete(CONSUMER_NAME);
        }

        @Test
        void test(ApiSixProperty property) {
            consumerApiClient = new ConsumerApiClient(property);
            credentialApiClient = new CredentialApiClient(property);
            var consumer = ConsumerRequest.builder()
                    .username(CONSUMER_NAME)
                    .desc("This is a test consumer")
                    .labels(Map.of("env", "test"))
                    .build();
            consumerApiClient.create(consumer);
            var basicAuthPlugin = BasicAuthPluginConfiguration.builder()
                    .username("test")
                    .password("test")
                    .build();
            var credential = CredentialRequest.builder()
                    .name("test-credential")
                    .plugin(basicAuthPlugin.getName(), basicAuthPlugin)
                    .desc("This is a test credential")
                    .labels(Map.of("env", "test"))
                    .build();
            credentialApiClient.apply(CONSUMER_NAME, "test-credential", credential);
            credentialApiClient.delete(CONSUMER_NAME, "test-credential");
            assertThrowsExactly(
                    ApiSixException.class, () -> credentialApiClient.getById(CONSUMER_NAME, "test-credential"));
        }
    }
}
