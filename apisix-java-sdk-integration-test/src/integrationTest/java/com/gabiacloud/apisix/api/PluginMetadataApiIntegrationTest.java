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
import com.gabiacloud.apisix.plugin.FileLoggerPluginMetadataConfiguration;
import java.util.Map;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.DisabledIfEnvironmentVariable;

@ApiSixTest
// 알려진 이슈: apisix 3.13.0, 3.14.1은 plugin_metadata를 DELETE한 뒤 재조회하면
// 정상 404 JSON 대신 500(HTML) 응답을 반환하는 apisix 자체 버그가 있어
// PluginMetadataApiIntegrationTest의 일부 테스트가 실패한다. 3.15.0부터 해결됨.
// SDK 문제가 아니므로 별도 워크어라운드 없이 알려진 실패로 남겨둔다.
@DisabledIfEnvironmentVariable(named = "APISIX_IMAGE", matches = "docker.io/apache/apisix:3.13.0-debian")
@DisabledIfEnvironmentVariable(named = "APISIX_IMAGE", matches = "docker.io/apache/apisix:3.14.1-debian")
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
        @DisplayName("[실패] 존재하지 않는 ID면 null 반환")
        void throwsExceptionWhenPluginMetadataDoesNotExist() {
            assertNull(api.findById(nonExistentPluginName, FileLoggerPluginMetadataConfiguration.class));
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

            assertNull(api.findById(pluginMetadata.getName(), FileLoggerPluginMetadataConfiguration.class));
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

            assertNull(api.findById(pluginMetadata.getName(), FileLoggerPluginMetadataConfiguration.class));
        }
    }
}
