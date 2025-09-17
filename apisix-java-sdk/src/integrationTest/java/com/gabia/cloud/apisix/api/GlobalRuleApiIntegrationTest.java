package com.gabia.cloud.apisix.api;

import static org.junit.jupiter.api.Assertions.*;

import com.gabia.cloud.apisix.annotation.ApiSixTest;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.GlobalRule;
import com.gabia.cloud.apisix.model.GlobalRuleRequest;
import com.gabia.cloud.apisix.plugin.BasicAuthPluginConfiguration;
import com.gabia.cloud.apisix.plugin.CorsPluginConfiguration;
import com.gabia.cloud.apisix.plugin.IpRestrictionPluginConfiguration;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
class GlobalRuleApiIntegrationTest {

    @Nested
    @DisplayName("[Success] Apply Global Rule by ID")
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
            } catch (ApiSixException | NoSuchElementException ignored) {
                // Ignore exception during cleanup
            }
        }

        @Test
        void test() {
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
    @DisplayName("[Success] Find Global Rule by ID")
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
            } catch (ApiSixException | NoSuchElementException ignored) {
                // Ignore exception during cleanup
            }
        }

        @Test
        void test() {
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
    @DisplayName("[Success] Get All Global Rules")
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
                } catch (ApiSixException | NoSuchElementException ignored) {
                    // Ignore exception during cleanup
                }
            }
        }

        @Test
        void test() {
            var result =
                    StreamSupport.stream(api.findAll().spliterator(), false).toList();

            assertNotNull(result);
            assertTrue(result.size() >= 2);

            var foundIds = result.stream().map(GlobalRule::getId).toList();
            assertTrue(foundIds.containsAll(globalRuleIds));
        }
    }

    @Nested
    @DisplayName("[Success] Delete Global Rule by ID")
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
        void test() {
            api.delete(() -> globalRuleId);

            assertThrowsExactly(NoSuchElementException.class, () -> api.findById(globalRuleId));
        }
    }

    @Nested
    @DisplayName("[Success] Find Global Rule by Entity")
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
            } catch (ApiSixException | NoSuchElementException ignored) {
                // Ignore exception during cleanup
            }
        }

        @Test
        void test() {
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
