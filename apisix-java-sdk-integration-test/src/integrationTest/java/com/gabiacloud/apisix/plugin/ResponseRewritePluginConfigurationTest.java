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
import java.util.Map;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
public class ResponseRewritePluginConfigurationTest {

    @Nested
    final class AddResponseRewrite {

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
        @DisplayName("[성공] response-rewrite 플러그인 추가")
        void addsResponseRewriteConfig() {
            var config = ResponseRewritePluginConfiguration.builder()
                    .statusCode(404)
                    .headers(ResponseRewritePluginConfiguration.HeadersConfiguration.builder()
                            .set(Map.of("Content-Type", "application/xml"))
                            .build())
                    .body(
                            "\"<?xml version=\"1.0\" encoding=\"UTF-8\"?><Error><Code>NoSuchBucket</Code><Message>The specified bucket does not exist.</Message></Error>")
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
            assertEquals(config.getBody(), result.getBody());
            assertEquals(config.getStatusCode(), result.getStatusCode());
            assertEquals(config.getHeaders(), result.getHeaders());
        }
    }
}
