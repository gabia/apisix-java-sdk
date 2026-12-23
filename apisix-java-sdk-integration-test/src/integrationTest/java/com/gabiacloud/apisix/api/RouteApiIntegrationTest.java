/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.api;

import static org.junit.jupiter.api.Assertions.*;

import com.gabiacloud.apisix.annotation.ApiSixTest;
import com.gabiacloud.apisix.exception.ApiSixException;
import com.gabiacloud.apisix.model.Route;
import com.gabiacloud.apisix.model.RouteRequest;
import com.gabiacloud.apisix.model.UpstreamRequest;
import com.gabiacloud.apisix.plugin.BasicAuthPluginConfiguration;
import com.gabiacloud.apisix.plugin.CorsPluginConfiguration;
import com.gabiacloud.apisix.property.ApiSixProperty;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@ApiSixTest
class RouteApiIntegrationTest {

    @Nested
    class CreateRoute {

        private RouteApi api;

        @BeforeEach
        void beforeEach(RouteApi api) {
            this.api = api;
        }

        @Test
        @DisplayName("[성공] Route 생성")
        void createsRoute() {

            var corsPlugin = CorsPluginConfiguration.builder()
                    .allowOrigins("*")
                    .allowMethods("GET,POST,PUT,DELETE")
                    .allowHeaders("Content-Type,Authorization")
                    .exposeHeaders("X-Total-Count")
                    .maxAge(600)
                    .build();
            var request = RouteRequest.builder()
                    .uri("/*")
                    .hosts(Set.of("test.s3.example.com", "test.private.s3.example.com"))
                    .plugin(corsPlugin)
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();

            var entity = api.create(request);
            assertNotNull(entity);
        }
    }

    @Nested
    class ApplyRouteById {
        private static final String id = "test-route";

        private RouteApi api;

        @BeforeEach
        void beforeEach(RouteApi api) {
            this.api = api;
        }

        @Test
        @DisplayName("[성공] ID로 Route 생성")
        void appliesRouteById() {
            var route = RouteRequest.builder()
                    .uri("/*")
                    .hosts(Set.of("test.s3.example.com", "test.private.s3.example.com"))
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();

            api.apply(id, route);
        }
    }

    @Nested
    class FindRouteById {

        private RouteApi api;

        private Route route;

        @BeforeEach
        void beforeEach(RouteApi api) {
            this.api = api;

            var corsPlugin = CorsPluginConfiguration.builder()
                    .allowOrigins("https://somedomain.com:8081")
                    .allowMethods("GET,POST,PUT,DELETE")
                    .allowHeaders("Content-Type,Authorization")
                    .exposeHeaders("X-Total-Count")
                    .maxAge(600)
                    .build();
            var basicAuthPlugin =
                    BasicAuthPluginConfiguration.builder().hideCredentials(true).build();
            var route = RouteRequest.builder()
                    .uri("/*")
                    .hosts(Set.of("test.s3.example.com", "test.private.s3.example.com"))
                    .plugin(corsPlugin)
                    .plugin(basicAuthPlugin)
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();

            this.route = api.create(route);
        }

        @AfterEach
        void afterEach() {
            if (route == null) return;

            try {
                api.delete(route);
            } catch (ApiSixException ignored) {
                // Ignore exception during cleanup
            }
        }

        @Test
        @DisplayName("[성공] ID로 Route 조회")
        void findsRouteById() {

            var result = api.findById(this.route);
            assertNotNull(result);
            assertEquals(route.getUri(), result.getUri());
            assertEquals(route.getHosts(), result.getHosts());
            assertNotNull(result.getPlugins());

            var corsExpected = route.getPlugin("cors", CorsPluginConfiguration.class);
            assert corsExpected != null;

            var corsActual = result.getPlugin("cors", CorsPluginConfiguration.class);
            assertNotNull(corsActual);
            assertEquals(corsExpected.getAllowOrigins(), corsActual.getAllowOrigins());
            assertEquals(corsExpected.getAllowMethods(), corsActual.getAllowMethods());
            assertEquals(corsExpected.getAllowHeaders(), corsActual.getAllowHeaders());
            assertEquals(corsExpected.getExposeHeaders(), corsActual.getExposeHeaders());
            assertEquals(corsExpected.getMaxAge(), corsActual.getMaxAge());

            var basicAuthExpected = route.getPlugin("basic-auth", BasicAuthPluginConfiguration.class);
            assert basicAuthExpected != null;

            var basicAuthActual = result.getPlugin("basic-auth", BasicAuthPluginConfiguration.class);
            assertNotNull(basicAuthActual);
            assertEquals(basicAuthExpected.getHideCredentials(), basicAuthActual.getHideCredentials());
            assertNotNull(result.getUpstream());
            assert route.getUpstream() != null;
            assertEquals(route.getUpstream().getNodes(), result.getUpstream().getNodes());
        }
    }

    @Nested
    class ApplyFoundRoute {

        private RouteApi api;

        private ApiSixProperty property;

        private Route route;

        @BeforeEach
        void beforeEach(RouteApi api, ApiSixProperty property) {
            this.api = api;
            this.property = property;
        }

        @AfterEach
        void afterEach() {
            if (route == null) return;

            try {
                api.delete(route);
            } catch (ApiSixException ignored) {
                // Ignore exception during cleanup
            }
        }

        @ParameterizedTest(name = "{0}")
        @ValueSource(strings = {"status", "enable_websocket"})
        @DisplayName("[성공] 값 없이 생성한 Route 를 조회 결과로 다시 적용, 저장된 값 유지")
        void keepsStoredUnsetField(String field) {
            this.route = api.create(RouteRequest.builder()
                    .uri("/*")
                    .host("test.s3.example.com")
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build());
            var before = StoredResource.read(property, "routes/" + route.getId());

            reapplyFoundRoute();

            var after = StoredResource.read(property, "routes/" + route.getId());
            assertEquals(before.field(field), after.field(field));
        }

        @Test
        @DisplayName("[성공] 비활성 Route 를 조회 결과로 다시 적용, 비활성 상태 유지")
        void keepsDisabledRoute() {
            this.route = api.create(RouteRequest.builder()
                    .uri("/*")
                    .host("test.s3.example.com")
                    .status(0)
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build());

            reapplyFoundRoute();

            var after = StoredResource.read(property, "routes/" + route.getId());
            assertEquals(Optional.of("0"), after.field("status"));
        }

        private void reapplyFoundRoute() {
            var found = api.findById(route);
            assertNotNull(found);
            api.apply(found, RouteRequest.from(found).desc("updated").build());
            assertEquals("updated", Objects.requireNonNull(api.findById(route)).getDesc());
        }
    }

    @Nested
    class GetAllRoutes {

        private RouteApi api;

        private List<Route> routes = new LinkedList<>();

        @BeforeEach
        void beforeEach(RouteApi api) {
            this.api = api;

            var route1 = RouteRequest.builder()
                    .uri("/*")
                    .hosts(Set.of("test.s3.example.com", "test.private.s3.example.com"))
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();
            routes.add(api.create(route1));
            var route2 = RouteRequest.builder()
                    .uris(Set.of("/test2", "/test3"))
                    .host("test2.s3.example.com")
                    .upstream(UpstreamRequest.builder()
                            .type("roundrobin")
                            .node("172.19.0.12:80", 1)
                            .node("172.19.0.13:80", 2)
                            .build())
                    .build();
            routes.add(api.create(route2));
        }

        @AfterEach
        void afterEach() {
            for (var route : routes) {
                try {
                    api.delete(route);
                } catch (ApiSixException ignored) {
                    // Ignore exception during cleanup
                }
            }
        }

        @Test
        @DisplayName("[성공] 전체 Route 조회")
        void findsAllRoutes() {

            var result =
                    StreamSupport.stream(api.findAll().spliterator(), false).toList();

            assertNotNull(result);
            assertTrue(result.size() >= 2);
        }
    }

    @Nested
    class DeleteRouteById {

        private Route route;

        private RouteApi api;

        @BeforeEach
        void beforeEach(RouteApi api) {
            this.api = api;

            var route = RouteRequest.builder()
                    .uri("/*")
                    .hosts(Set.of("test.s3.example.com", "test.private.s3.example.com"))
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();
            this.route = api.create(route);
        }

        @Test
        @DisplayName("[성공] ID로 Route 삭제")
        void deletesRouteById() {
            api.delete(route);

            assertNull(api.findById(route));
        }
    }
}
