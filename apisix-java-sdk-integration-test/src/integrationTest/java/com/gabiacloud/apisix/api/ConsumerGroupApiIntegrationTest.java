/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.api;

import static org.junit.jupiter.api.Assertions.*;

import com.gabiacloud.apisix.annotation.ApiSixTest;
import com.gabiacloud.apisix.exception.ApiSixException;
import com.gabiacloud.apisix.model.ConsumerGroup;
import com.gabiacloud.apisix.model.ConsumerGroupRequest;
import com.gabiacloud.apisix.plugin.BasicAuthPluginConfiguration;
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
        @DisplayName("[성공] 전체 Consumer Group 조회")
        void findsAllConsumerGroups() {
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
        @DisplayName("[성공] ID로 Consumer Group 조회")
        void findsConsumerGroupById() {
            var item = api.findById("test-group");

            assertNotNull(item);
            assertEquals("test-group", item.getId());
        }

        @Test
        @DisplayName("[실패] 존재하지 않는 ID면 null을 반환")
        void returnsNullWhenConsumerGroupDoesNotExist() {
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
        @DisplayName("[성공] Consumer Group 생성")
        void appliesConsumerGroup() {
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
        @DisplayName("[성공] 플러그인과 함께 Consumer Group 생성")
        void appliesConsumerGroupWithPlugin() {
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
        @DisplayName("[성공] 플러그인 없이 Consumer Group 생성")
        void appliesConsumerGroupWithEmptyPlugins() {
            var request = ConsumerGroupRequest.builder().build();

            group = api.apply("test-group-empty-plugins", request);

            assertNotNull(group);
            assertEquals("test-group-empty-plugins", group.getId());
            assertTrue(group.getPlugins().isEmpty());
        }
    }
}
