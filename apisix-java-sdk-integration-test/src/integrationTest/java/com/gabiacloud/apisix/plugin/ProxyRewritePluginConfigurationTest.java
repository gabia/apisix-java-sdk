/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.plugin;

import com.gabiacloud.apisix.annotation.ApiSixTest;
import com.gabiacloud.apisix.api.RouteApi;
import com.gabiacloud.apisix.model.Route;
import com.gabiacloud.apisix.model.RouteRequest;
import com.gabiacloud.apisix.model.UpstreamRequest;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
final class ProxyRewritePluginConfigurationTest {

    @Nested
    final class AddProxyRewriteConfig {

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
        @DisplayName("[성공] proxy-rewrite 플러그인 추가")
        void addsProxyRewriteConfig() {

            var config = ProxyRewritePluginConfiguration.builder()
                    .regexUri(List.of("^/(.*)", "/tygwak/$1"))
                    .host("localhost")
                    .headers(ProxyRewritePluginConfiguration.HeadersConfiguration.builder()
                            .add(Map.of("X-Forwarded-Host", "$host"))
                            .set(Map.of("X-Apisix-Consumer", "$consumer_name"))
                            .remove(Set.of("ApiKey"))
                            .build())
                    .method("GET")
                    .useRealRequestUriUnsafe(true)
                    .build();
            var route = RouteRequest.builder()
                    .uri("/*")
                    .plugin(config)
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();

            this.route = api.create(route);
        }
    }
}
