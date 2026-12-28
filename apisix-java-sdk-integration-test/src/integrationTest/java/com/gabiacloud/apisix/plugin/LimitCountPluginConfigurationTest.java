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
final class LimitCountPluginConfigurationTest {

    @Nested
    final class AddLimitCountConfig {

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
        @DisplayName("[성공] limit-count 플러그인 추가")
        void addsLimitCountConfig() {
            var config = LimitCountPluginConfiguration.builder()
                    .count(10)
                    .timeWindow(60)
                    .keyType("var")
                    .key("remote_addr")
                    .rejectedCode(429)
                    .rejectedMsg("Too Many Requests")
                    .policy("local")
                    .allowDegradation(false)
                    .showLimitQuotaHeader(true)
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
            assertEquals(config.getCount(), result.getCount());
            assertEquals(config.getTimeWindow(), result.getTimeWindow());
            assertEquals(config.getKeyType(), result.getKeyType());
            assertEquals(config.getKey(), result.getKey());
            assertEquals(config.getRejectedCode(), result.getRejectedCode());
            assertEquals(config.getRejectedMsg(), result.getRejectedMsg());
            assertEquals(config.getPolicy(), result.getPolicy());
            assertEquals(config.getAllowDegradation(), result.getAllowDegradation());
            assertEquals(config.getShowLimitQuotaHeader(), result.getShowLimitQuotaHeader());
        }
    }
}
