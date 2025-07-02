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
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@ApiSixTest
public class ConsumerApiClientTest {

    @Test
    @DisplayName("[Success] Create Consumer")
    void createTest(ApiSixProperty property) {
        var apiClient = new ConsumerApiClient(property);

        var corsPlugin = CORSPluginConfiguration.builder()
                .allowOrigin("127.0.0.1")
                .allowMethods("GET,POST,PUT,DELETE")
                .allowHeaders("Content-Type,Authorization")
                .exposeHeaders("X-Total-Count")
                .maxAge(600)
                .build();

        var consumer = ConsumerRequest.builder()
                .username("testuser")
                .desc("Test Consumer")
                .plugin(corsPlugin.getName(), corsPlugin)
                .labels(Map.of("env", "test"))
                .build();

        try {
            apiClient.create(consumer);
        } catch (Exception e) {
            fail();
        }

        // Clean up after test
        apiClient.delete(consumer.getUsername());
    }

    @Test
    @DisplayName("[Success] Get Consumer by ID")
    void getByIdTest(ApiSixProperty property) {
        var apiClient = new ConsumerApiClient(property);

        var username = "testuser";
        var consumer = ConsumerRequest.builder().username(username).build();

        apiClient.create(consumer);

        var result = apiClient.getById(username);
        assertNotNull(result);
        assertEquals(username, result.getUsername());

        // Clean up after test
        apiClient.delete(username);
    }

    @Test
    @DisplayName("[Failure] Get Consumer by Non-Existent ID")
    void getByIdNonExistentTest(ApiSixProperty property) {
        var apiClient = new ConsumerApiClient(property);

        var nonExistentUsername = "nonexistentuser";

        assertThrowsExactly(ApiSixException.class, () -> apiClient.getById(nonExistentUsername));
    }

    @Test
    @DisplayName("[Success] Get All Consumers")
    void getAllTest(ApiSixProperty property) {
        var apiClient = new ConsumerApiClient(property);

        var consumer1 = ConsumerRequest.builder().username("testuser1").build();

        apiClient.create(consumer1);

        var consumer2 = ConsumerRequest.builder().username("testuser2").build();

        apiClient.create(consumer2);

        var result = apiClient.getAll();
        assertEquals(2, result.size());

        // Clean up after test
        apiClient.delete(consumer1.getUsername());
        apiClient.delete(consumer2.getUsername());
    }

    @Test
    @DisplayName("[Success] Delete Consumer by ID")
    void deleteTest(ApiSixProperty property) {
        var apiClient = new ConsumerApiClient(property);

        var username = "testuser";
        var consumer = ConsumerRequest.builder().username(username).build();

        apiClient.create(consumer);
        apiClient.delete(username);

        assertThrowsExactly(ApiSixException.class, () -> apiClient.getById(username));
    }
}
