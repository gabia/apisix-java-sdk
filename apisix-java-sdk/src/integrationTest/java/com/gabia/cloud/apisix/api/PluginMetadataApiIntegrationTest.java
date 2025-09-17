package com.gabia.cloud.apisix.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

import com.gabia.cloud.apisix.annotation.ApiSixTest;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.plugin.FileLoggerPluginMetadataConfiguration;
import java.util.Map;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
class PluginMetadataApiIntegrationTest {

    @Nested
    @DisplayName("[Success] Apply Plugin Metadata")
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
            } catch (NoSuchElementException | ApiSixException ignored) {
            }
        }

        @Test
        void test() {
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
    @DisplayName("[Success] Find Plugin Metadata by ID")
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
            } catch (NoSuchElementException | ApiSixException ignored) {
            }
        }

        @Test
        void test() {
            var result = api.findById(pluginName, FileLoggerPluginMetadataConfiguration.class);

            assertNotNull(result);
            assertEquals(pluginName, result.getName());
            assertEquals(pluginMetadata.getLogFormat(), result.getLogFormat());
        }
    }

    @Nested
    @DisplayName("[Failure] Find Plugin Metadata by Non-Existent ID")
    class FindPluginMetadataByNonExistentId {
        private static final String nonExistentPluginName = "nonexistent-plugin";

        private PluginMetadataApi api;

        @BeforeEach
        void beforeEach(PluginMetadataApi api) {
            this.api = api;
        }

        @Test
        void test() {
            assertThrowsExactly(
                    ApiSixException.class,
                    () -> api.findById(nonExistentPluginName, FileLoggerPluginMetadataConfiguration.class));
        }
    }

    @Nested
    @DisplayName("[Success] Delete Plugin Metadata by ID")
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
        void test() {
            api.delete(pluginMetadata);

            assertThrowsExactly(
                    ApiSixException.class,
                    () -> api.findById(pluginMetadata.getName(), FileLoggerPluginMetadataConfiguration.class));
        }
    }

    @Nested
    @DisplayName("[Success] Delete Plugin Metadata by Configuration")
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
        void test() {
            api.delete(pluginMetadata.getName());

            assertThrowsExactly(
                    ApiSixException.class,
                    () -> api.findById(pluginMetadata.getName(), FileLoggerPluginMetadataConfiguration.class));
        }
    }
}
