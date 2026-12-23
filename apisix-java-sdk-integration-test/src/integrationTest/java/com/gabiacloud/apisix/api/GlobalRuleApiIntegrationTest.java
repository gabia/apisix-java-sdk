/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.api;

import static org.junit.jupiter.api.Assertions.*;

import com.gabiacloud.apisix.annotation.ApiSixTest;
import com.gabiacloud.apisix.exception.ApiSixException;
import com.gabiacloud.apisix.model.GlobalRule;
import com.gabiacloud.apisix.model.GlobalRuleRequest;
import com.gabiacloud.apisix.plugin.BasicAuthPluginConfiguration;
import com.gabiacloud.apisix.plugin.CorsPluginConfiguration;
import com.gabiacloud.apisix.plugin.IpRestrictionPluginConfiguration;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
class GlobalRuleApiIntegrationTest {

    @Nested
    class ApplyGlobalRuleById {
        private static final String id = "test-global-rule";

        private GlobalRuleApi api;

        @BeforeEach
        void beforeEach(GlobalRuleApi api) {
            this.api = api;
        }

        @AfterEach
        void afterEach() {
            try {
                api.delete(() -> id);
            } catch (ApiSixException ignored) {
                // Ignore exception during cleanup
            }
        }

        @Test
        @DisplayName("[성공] ID로 Global Rule 생성")
        void appliesGlobalRuleById() {
            var corsPlugin = CorsPluginConfiguration.builder()
                    .allowOrigins("*")
                    .allowMethods("GET,POST,PUT,DELETE")
                    .allowHeaders("Content-Type,Authorization")
                    .exposeHeaders("X-Total-Count")
                    .maxAge(600)
                    .build();

            var globalRule = GlobalRuleRequest.builder().plugin(corsPlugin).build();

            var result = api.apply(id, globalRule);
            assertNotNull(result);
            assertEquals(id, result.getId());

            var appliedCorsPlugin = result.getPlugin("cors", CorsPluginConfiguration.class);
            assertNotNull(appliedCorsPlugin);
            assertEquals(corsPlugin.getAllowOrigins(), appliedCorsPlugin.getAllowOrigins());
            assertEquals(corsPlugin.getAllowMethods(), appliedCorsPlugin.getAllowMethods());
            assertEquals(corsPlugin.getAllowHeaders(), appliedCorsPlugin.getAllowHeaders());
            assertEquals(corsPlugin.getExposeHeaders(), appliedCorsPlugin.getExposeHeaders());
            assertEquals(corsPlugin.getMaxAge(), appliedCorsPlugin.getMaxAge());
        }
    }

    @Nested
    class FindGlobalRuleById {

        private GlobalRuleApi api;

        private String globalRuleId;

        @BeforeEach
        void beforeEach(GlobalRuleApi api) {
            this.api = api;
            this.globalRuleId = "test-find-global-rule";

            var corsPlugin = CorsPluginConfiguration.builder()
                    .allowOrigins("https://example.com")
                    .allowMethods("GET,POST,PUT,DELETE")
                    .allowHeaders("Content-Type,Authorization")
                    .exposeHeaders("X-Total-Count")
                    .maxAge(600)
                    .build();

            var basicAuthPlugin =
                    BasicAuthPluginConfiguration.builder().hideCredentials(true).build();

            var globalRule = GlobalRuleRequest.builder()
                    .plugin(corsPlugin)
                    .plugin(basicAuthPlugin)
                    .build();

            api.apply(globalRuleId, globalRule);
        }

        @AfterEach
        void afterEach() {
            if (globalRuleId == null) return;

            try {
                api.delete(() -> globalRuleId);
            } catch (ApiSixException ignored) {
                // Ignore exception during cleanup
            }
        }

        @Test
        @DisplayName("[성공] ID로 Global Rule 조회")
        void findsGlobalRuleById() {
            var result = api.findById(globalRuleId);
            assertNotNull(result);
            assertEquals(globalRuleId, result.getId());
            assertNotNull(result.getPlugins());

            var corsPlugin = result.getPlugin("cors", CorsPluginConfiguration.class);
            assertNotNull(corsPlugin);
            assertEquals("https://example.com", corsPlugin.getAllowOrigins());
            assertEquals("GET,POST,PUT,DELETE", corsPlugin.getAllowMethods());
            assertEquals("Content-Type,Authorization", corsPlugin.getAllowHeaders());
            assertEquals("X-Total-Count", corsPlugin.getExposeHeaders());
            assertEquals(600, corsPlugin.getMaxAge());

            var basicAuthPlugin = result.getPlugin("basic-auth", BasicAuthPluginConfiguration.class);
            assertNotNull(basicAuthPlugin);
            assertTrue(basicAuthPlugin.getHideCredentials());
        }
    }

    @Nested
    class GetAllGlobalRules {

        private GlobalRuleApi api;

        private List<String> globalRuleIds = new LinkedList<>();

        @BeforeEach
        void beforeEach(GlobalRuleApi api) {
            this.api = api;

            var corsPlugin = CorsPluginConfiguration.builder()
                    .allowOrigins("*")
                    .allowMethods("GET,POST")
                    .allowHeaders("Content-Type")
                    .build();

            var globalRule1 = GlobalRuleRequest.builder().plugin(corsPlugin).build();

            String id1 = "test-global-rule-1";
            api.apply(id1, globalRule1);
            globalRuleIds.add(id1);

            var ipRestrictionPlugin = IpRestrictionPluginConfiguration.builder()
                    .whitelist("127.0.0.1")
                    .build();

            var globalRule2 =
                    GlobalRuleRequest.builder().plugin(ipRestrictionPlugin).build();

            String id2 = "test-global-rule-2";
            api.apply(id2, globalRule2);
            globalRuleIds.add(id2);
        }

        @AfterEach
        void afterEach() {
            for (var id : globalRuleIds) {
                try {
                    api.delete(() -> id);
                } catch (ApiSixException ignored) {
                    // Ignore exception during cleanup
                }
            }
        }

        @Test
        @DisplayName("[성공] 전체 Global Rule 조회")
        void findsAllGlobalRules() {
            var result =
                    StreamSupport.stream(api.findAll().spliterator(), false).toList();

            assertNotNull(result);
            assertTrue(result.size() >= 2);

            var foundIds = result.stream().map(GlobalRule::getId).toList();
            assertTrue(foundIds.containsAll(globalRuleIds));
        }
    }

    @Nested
    class DeleteGlobalRuleById {

        private String globalRuleId;

        private GlobalRuleApi api;

        @BeforeEach
        void beforeEach(GlobalRuleApi api) {
            this.api = api;
            this.globalRuleId = "test-delete-global-rule";

            var corsPlugin = CorsPluginConfiguration.builder()
                    .allowOrigins("*")
                    .allowMethods("GET,POST")
                    .build();

            var globalRule = GlobalRuleRequest.builder().plugin(corsPlugin).build();

            api.apply(globalRuleId, globalRule);
        }

        @Test
        @DisplayName("[성공] ID로 Global Rule 삭제")
        void deletesGlobalRuleById() {
            api.delete(() -> globalRuleId);

            assertNull(api.findById(globalRuleId));
        }
    }

    @Nested
    class FindGlobalRuleByEntity {

        private GlobalRuleApi api;

        private GlobalRule globalRule;

        @BeforeEach
        void beforeEach(GlobalRuleApi api) {
            this.api = api;

            var corsPlugin = CorsPluginConfiguration.builder()
                    .allowOrigins("https://test.example.com")
                    .allowMethods("GET,POST,PUT")
                    .build();

            var globalRuleRequest =
                    GlobalRuleRequest.builder().plugin(corsPlugin).build();

            this.globalRule = api.apply("test-entity-global-rule", globalRuleRequest);
        }

        @AfterEach
        void afterEach() {
            if (globalRule == null) return;

            try {
                api.delete(globalRule);
            } catch (ApiSixException ignored) {
                // Ignore exception during cleanup
            }
        }

        @Test
        @DisplayName("[성공] 엔티티로 Global Rule 조회")
        void findsGlobalRuleByEntity() {
            var result = api.findById(globalRule);
            assertNotNull(result);
            assertEquals(globalRule.getId(), result.getId());

            var corsPlugin = result.getPlugin("cors", CorsPluginConfiguration.class);
            assertNotNull(corsPlugin);
            assertEquals("https://test.example.com", corsPlugin.getAllowOrigins());
            assertEquals("GET,POST,PUT", corsPlugin.getAllowMethods());
        }
    }
}
