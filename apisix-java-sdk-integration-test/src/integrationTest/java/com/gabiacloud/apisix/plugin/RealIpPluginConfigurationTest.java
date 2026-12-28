/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.plugin;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.gabiacloud.apisix.annotation.ApiSixTest;
import com.gabiacloud.apisix.api.RouteApi;
import com.gabiacloud.apisix.model.Route;
import com.gabiacloud.apisix.model.RouteRequest;
import com.gabiacloud.apisix.model.UpstreamRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
final class RealIpPluginConfigurationTest {

    @Nested
    final class AddRealIpConfig {

        private Route route;

        private RouteApi api;

        @BeforeEach
        void beforeEach(RouteApi api) {
            this.api = api;
        }

        @AfterEach
        void tearDown() {
            if (route == null) return;

            api.delete(route);
        }

        @Test
        @DisplayName("[성공] real-ip 플러그인 추가")
        void addsRealIpConfig() {
            var config = RealIpPluginConfiguration.builder()
                    .source("http_x_forwarded_for")
                    .trustedAddress("127.0.0.1/32")
                    .trustedAddress("192.128.0.0/16")
                    .recursive(true)
                    .build();

            var route = RouteRequest.builder()
                    .uri("/*")
                    .plugin(config)
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();

            this.route = api.create(route);

            var result = this.route.getPlugin(config.getName(), config.getClass());

            assertNotNull(result);
            assertEquals(config.getSource(), result.getSource());
            assertEquals(config.getTrustedAddresses(), result.getTrustedAddresses());
            assertEquals(config.getRecursive(), result.getRecursive());
        }
    }
}
