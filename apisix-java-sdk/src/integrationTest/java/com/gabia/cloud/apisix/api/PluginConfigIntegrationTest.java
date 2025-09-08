package com.gabia.cloud.apisix.api;

import static org.junit.jupiter.api.Assertions.*;

import com.gabia.cloud.apisix.annotation.ApiSixTest;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.PluginConfig;
import com.gabia.cloud.apisix.model.PluginConfigRequest;
import com.gabia.cloud.apisix.plugin.ProxyRewritePluginConfiguration;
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
final class PluginConfigIntegrationTest {

    @Nested
    class ListPluginConfig {

        private PluginConfigApi api;

        private final List<PluginConfig> configs = new LinkedList<>();

        @BeforeEach
        void beforeEach(PluginConfigApi api) {
            this.api = api;

            configs.add(api.apply(
                    "test-1",
                    PluginConfigRequest.builder()
                            .label("test-label", "value1")
                            .plugin(ProxyRewritePluginConfiguration.builder()
                                    .uri("/")
                                    .build())
                            .build()));
            configs.add(api.apply(
                    "test-2",
                    PluginConfigRequest.builder()
                            .label("test-label", "value1")
                            .plugin(ProxyRewritePluginConfiguration.builder()
                                    .uri("/")
                                    .build())
                            .build()));
        }

        @AfterEach
        void afterEach() {
            for (var config : configs) {
                try {
                    api.delete(config);
                } catch (ApiSixException ignored) {
                    // Ignore exception during cleanup
                }
            }
            configs.clear();
        }

        @Test
        @DisplayName("[성공] 목록 조회")
        void testListAll() {
            var actual =
                    StreamSupport.stream(api.findAll().spliterator(), false).toList();

            assertTrue(actual.size() >= configs.size(), "최초 생성한 플러그인 설정보다 많거나 같아야 한다.");
            for (var config : configs) {
                assertTrue(actual.stream().anyMatch(p -> p.getId().equals(config.getId())));
            }
        }
    }

    @Nested
    final class ApplyById {

        private PluginConfigApi api;

        private static final String CONFIG_ID = "test-apply-by-id";

        @BeforeEach
        void beforeEach(PluginConfigApi api) {
            this.api = api;
        }

        @AfterEach
        void afterEach() {
            try {
                var config = api.findById(CONFIG_ID);
                api.delete(config);
            } catch (NoSuchElementException | ApiSixException ignored) {
            }
        }

        @Test
        @DisplayName("[성공] ID로 플러그인 설정 생성")
        void testApplyById() {
            var config = api.apply(
                    CONFIG_ID,
                    PluginConfigRequest.builder()
                            .label("test-label", "value1")
                            .plugin(ProxyRewritePluginConfiguration.builder()
                                    .uri("/")
                                    .build())
                            .build());

            assertEquals(CONFIG_ID, config.getId());
            assertEquals(1, config.getPlugins().size());
            assertNotNull(config.getPlugin("proxy-rewrite"));
        }

        @Test
        @DisplayName("[성공] ID로 플러그인 설정 수정")
        void testUpdateById() {
            var config = api.apply(
                    CONFIG_ID,
                    PluginConfigRequest.builder()
                            .label("test-label", "value1")
                            .plugin(ProxyRewritePluginConfiguration.builder()
                                    .uri("/")
                                    .build())
                            .build());

            var updated = api.apply(
                    CONFIG_ID,
                    PluginConfigRequest.from(config)
                            .label("test-label2", "value2")
                            .build());

            assertEquals(CONFIG_ID, updated.getId());
            assertNotNull(updated.getLabels());
            assertEquals(2, updated.getLabels().size());
            assertTrue(updated.getLabels().containsKey("test-label"));
        }
    }

    @Nested
    final class DeleteById {

        private PluginConfigApi api;

        private PluginConfig config;

        @BeforeEach
        void beforeEach(PluginConfigApi api) {
            this.api = api;
            this.config = api.apply(
                    "test-delete-by-id",
                    PluginConfigRequest.builder()
                            .label("test-label", "value1")
                            .plugin(ProxyRewritePluginConfiguration.builder()
                                    .uri("/")
                                    .build())
                            .build());
        }

        @Test
        @DisplayName("[성공] ID로 플러그인 설정 삭제")
        void test() {
            assertDoesNotThrow(() -> api.delete(config));
            assertThrows(NoSuchElementException.class, () -> api.findById(config.getId()));
        }
    }
}
