package com.gabia.cloud.apisix.api;

import static org.junit.jupiter.api.Assertions.*;

import com.gabia.cloud.apisix.annotation.ApiSixTest;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.ConsumerGroup;
import com.gabia.cloud.apisix.model.ConsumerGroupRequest;
import com.gabia.cloud.apisix.plugin.BasicAuthPluginConfiguration;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
final class ConsumerGroupApiIntegrationTest {

    @Nested
    final class FindAllTest {

        private ConsumerGroupApi api;

        private List<ConsumerGroup> groups = new LinkedList<>();

        @BeforeEach
        void beforeEach(ConsumerGroupApi api) {
            this.api = api;

            groups.add(api.apply(
                    "test-group-1",
                    ConsumerGroupRequest.builder()
                            .plugin(BasicAuthPluginConfiguration.builder()
                                    .username("test-user")
                                    .password("password")
                                    .build())
                            .build()));

            groups.add(api.apply(
                    "test-group-2",
                    ConsumerGroupRequest.builder()
                            .plugin(BasicAuthPluginConfiguration.builder()
                                    .username("test-user")
                                    .password("password")
                                    .build())
                            .build()));
            groups.add(api.apply(
                    "test-group-3",
                    ConsumerGroupRequest.builder()
                            .plugin(BasicAuthPluginConfiguration.builder()
                                    .username("test-user")
                                    .password("password")
                                    .build())
                            .build()));
            groups.add(api.apply(
                    "test-group-4",
                    ConsumerGroupRequest.builder()
                            .plugin(BasicAuthPluginConfiguration.builder()
                                    .username("test-user")
                                    .password("password")
                                    .build())
                            .build()));
        }

        @Test
        @DisplayName("[Success] Find all consumer groups")
        void findAll() {
            var items = StreamSupport.stream(api.findAll().spliterator(), false).toList();

            assertNotNull(items);
            assertFalse(items.isEmpty());
            assertTrue(items.size() >= groups.size());
        }
    }

    @Nested
    final class FindByIdTest {

        private ConsumerGroupApi api;

        private ConsumerGroup group;

        @BeforeEach
        void beforeEach(ConsumerGroupApi api) {
            this.api = api;

            group = api.apply(
                    "test-group",
                    ConsumerGroupRequest.builder()
                            .plugin(BasicAuthPluginConfiguration.builder()
                                    .username("test-user")
                                    .password("password")
                                    .build())
                            .build());
        }

        @AfterEach
        void afterEach() {
            try {
                api.delete(group);
            } catch (ApiSixException ignored) {
                // Ignore exception during cleanup
            }
        }

        @Test
        @DisplayName("[Success] Find consumer group by ID")
        void findById() {
            var item = api.findById("test-group");

            assertNotNull(item);
            assertEquals("test-group", item.getId());
        }

        @Test
        @DisplayName("[Failure] Find non-existing consumer group by ID")
        void findByIdNotFound() {
            assertNull(api.findById("non-existing-group"));
        }
    }

    @Nested
    final class ApplyTest {

        private ConsumerGroupApi api;

        private ConsumerGroup group;

        @BeforeEach
        void beforeEach(ConsumerGroupApi api) {
            this.api = api;
        }

        @AfterEach
        void afterEach() {
            if (group == null) return;

            try {
                api.delete(group);
            } catch (ApiSixException ignored) {
                // Ignore exception during cleanup
            }
        }

        @Test
        @DisplayName("[Success] Create or update consumer group")
        void testApply() {
            var request = ConsumerGroupRequest.builder()
                    .plugin(BasicAuthPluginConfiguration.builder()
                            .username("test-user")
                            .password("password")
                            .build())
                    .build();

            group = api.apply("test-group", request);

            assertNotNull(group);
            assertEquals("test-group", group.getId());
        }

        @Test
        @DisplayName("[Success] Create with plugin")
        void testApplyWithPlugin() {
            var request = ConsumerGroupRequest.builder()
                    .plugin(BasicAuthPluginConfiguration.builder()
                            .username("test-user")
                            .password("password")
                            .build())
                    .build();

            group = api.apply("test-group-with-plugin", request);

            assertNotNull(group);
            assertEquals("test-group-with-plugin", group.getId());
            assertNotNull(group.getPlugin("basic-auth"));
        }

        @Test
        @DisplayName("[Success] Create with empty plugin")
        void testApplyWithEmptyPlugins() {
            var request = ConsumerGroupRequest.builder().build();

            group = api.apply("test-group-empty-plugins", request);

            assertNotNull(group);
            assertEquals("test-group-empty-plugins", group.getId());
            assertTrue(group.getPlugins().isEmpty());
        }
    }
}
