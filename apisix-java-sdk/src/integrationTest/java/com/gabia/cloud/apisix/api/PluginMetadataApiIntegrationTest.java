package com.gabia.cloud.apisix.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

import com.gabia.cloud.apisix.annotation.ApiSixTest;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.plugin.FileLoggerPluginMetadataConfiguration;
import java.util.Map;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
class PluginMetadataApiIntegrationTest {

    @Nested
    class ApplyPluginMetadata {

        private PluginMetadataApi api;

        private FileLoggerPluginMetadataConfiguration pluginMetadata;

        @BeforeEach
        void beforeEach(PluginMetadataApi api) {
            this.api = api;
        }

        @AfterEach
        void tearDown() {
            if (pluginMetadata == null) return;

            try {
                api.delete(pluginMetadata);
            } catch (ApiSixException ignored) {
            }
        }

        @Test
        @DisplayName("[성공] Plugin Metadata 생성")
        void appliesPluginMetadata() {
            pluginMetadata = FileLoggerPluginMetadataConfiguration.builder()
                    .logFormat(Map.of(
                            "host", "$host",
                            "@timestamp", "$time_iso8601",
                            "client_ip", "$remote_addr"))
                    .build();

            api.apply(pluginMetadata);
        }
    }

    @Nested
    class FindPluginMetadataById {

        private static final String pluginName = "file-logger";

        private PluginMetadataApi api;

        private FileLoggerPluginMetadataConfiguration pluginMetadata;

        @BeforeEach
        void beforeEach(PluginMetadataApi api) {
            this.api = api;

            pluginMetadata = FileLoggerPluginMetadataConfiguration.builder()
                    .logFormat(Map.of(
                            "host", "$host",
                            "@timestamp", "$time_iso8601",
                            "client_ip", "$remote_addr"))
                    .build();

            api.apply(pluginMetadata);
        }

        @AfterEach
        void tearDown() {
            try {
                api.delete(pluginMetadata);
            } catch (ApiSixException ignored) {
            }
        }

        @Test
        @DisplayName("[성공] ID로 Plugin Metadata 조회")
        void findsPluginMetadataById() {
            var result = api.findById(pluginName, FileLoggerPluginMetadataConfiguration.class);

            assertNotNull(result);
            assertEquals(pluginName, result.getName());
            assertEquals(pluginMetadata.getLogFormat(), result.getLogFormat());
        }
    }

    @Nested
    class FindPluginMetadataByNonExistentId {
        private static final String nonExistentPluginName = "nonexistent-plugin";

        private PluginMetadataApi api;

        @BeforeEach
        void beforeEach(PluginMetadataApi api) {
            this.api = api;
        }

        @Test
        @DisplayName("[실패] 존재하지 않는 ID면 예외 발생")
        void throwsExceptionWhenPluginMetadataDoesNotExist() {
            assertThrowsExactly(
                    ApiSixException.class,
                    () -> api.findById(nonExistentPluginName, FileLoggerPluginMetadataConfiguration.class));
        }
    }

    @Nested
    class DeletePluginMetadataById {

        private PluginMetadataApi api;

        private FileLoggerPluginMetadataConfiguration pluginMetadata;

        @BeforeEach
        void beforeEach(PluginMetadataApi api) {
            this.api = api;

            pluginMetadata = FileLoggerPluginMetadataConfiguration.builder()
                    .logFormat(Map.of(
                            "host", "$host",
                            "@timestamp", "$time_iso8601",
                            "client_ip", "$remote_addr"))
                    .build();

            api.apply(pluginMetadata);
        }

        @Test
        @DisplayName("[성공] ID로 Plugin Metadata 삭제")
        void deletesPluginMetadataById() {
            api.delete(pluginMetadata);

            assertThrowsExactly(
                    ApiSixException.class,
                    () -> api.findById(pluginMetadata.getName(), FileLoggerPluginMetadataConfiguration.class));
        }
    }

    @Nested
    class DeletePluginMetadataByConfiguration {

        private PluginMetadataApi api;

        private FileLoggerPluginMetadataConfiguration pluginMetadata;

        @BeforeEach
        void beforeEach(PluginMetadataApi api) {
            this.api = api;

            pluginMetadata = FileLoggerPluginMetadataConfiguration.builder()
                    .logFormat(Map.of(
                            "host", "$host",
                            "@timestamp", "$time_iso8601",
                            "client_ip", "$remote_addr"))
                    .build();

            api.apply(pluginMetadata);
        }

        @Test
        @DisplayName("[성공] 설정 객체로 Plugin Metadata 삭제")
        void deletesPluginMetadataByConfiguration() {
            api.delete(pluginMetadata.getName());

            assertThrowsExactly(
                    ApiSixException.class,
                    () -> api.findById(pluginMetadata.getName(), FileLoggerPluginMetadataConfiguration.class));
        }
    }
}
