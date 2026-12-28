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
import java.net.HttpURLConnection;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
final class FaultInjectionPluginConfigurationTest {

    @Nested
    final class AddFaultInjectionConfig {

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
        @DisplayName("[성공] fault-injection 플러그인 추가")
        void addsFaultInjectionConfig() {
            var config = FaultInjectionPluginConfiguration.builder()
                    .abort(FaultInjectionPluginConfiguration.AbortConfiguration.builder()
                            .httpStatus(HttpURLConnection.HTTP_NO_CONTENT)
                            .vars(List.of(List.of(List.of("route_id", "~~", "^fault-injection-"))))
                            .build())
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
            assertEquals(config.getAbort().getHttpStatus(), result.getAbort().getHttpStatus());
            assertEquals(config.getAbort().getVars(), result.getAbort().getVars());
        }
    }
}
