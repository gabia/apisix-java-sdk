package com.gabia.cloud.apisix.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.fail;

import com.gabia.cloud.apisix.annotation.ApiSixTest;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.RouteRequest;
import com.gabia.cloud.apisix.model.UpstreamRequest;
import com.gabia.cloud.apisix.plugin.BasicAuthPluginConfiguration;
import com.gabia.cloud.apisix.plugin.CORSPluginConfiguration;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.util.Set;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
public class RouteApiClientTest {
    @Nested
    @DisplayName("[Success] Create Route")
    class CreateRoute {
        private static RouteApiClient apiClient;
        private static String id;

        @AfterAll
        static void tearDown() {
            if (id != null) apiClient.delete(id);
        }

        @Test
        void test(ApiSixProperty property) {
            apiClient = new RouteApiClient(property);
            var corsPlugin = CORSPluginConfiguration.builder()
                    .allowOrigin("127.0.0.1")
                    .allowMethods("GET,POST,PUT,DELETE")
                    .allowHeaders("Content-Type,Authorization")
                    .exposeHeaders("X-Total-Count")
                    .maxAge(600)
                    .build();
            var route = RouteRequest.builder()
                    .uri("/*")
                    .hosts(Set.of("test.s3.gabiacloud.com", "test.private.s3.gabiacloud.com"))
                    .plugin(corsPlugin.getName(), corsPlugin)
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();
            try {
                id = apiClient.create(route);
                assertNotNull(id);
            } catch (Exception e) {
                fail();
            }
        }
    }

    @Nested
    @DisplayName("[Success] Create Route by ID")
    class ApplyRouteById {
        private static RouteApiClient apiClient;
        private static final String id = "1";

        @AfterAll
        static void tearDown() {
            apiClient.delete(id);
        }

        @Test
        void test(ApiSixProperty property) {
            apiClient = new RouteApiClient(property);
            var route = RouteRequest.builder()
                    .uri("/*")
                    .hosts(Set.of("test.s3.gabiacloud.com", "test.private.s3.gabiacloud.com"))
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();
            try {
                apiClient.apply(id, route);
            } catch (Exception e) {
                fail();
            }
        }
    }

    @Nested
    @DisplayName("[Success] Get Route by ID")
    class GetRouteById {
        private static RouteApiClient apiClient;
        private static String id;

        @AfterAll
        static void tearDown() {
            if (id != null) apiClient.delete(id);
        }

        @Test
        void test(ApiSixProperty property) {
            apiClient = new RouteApiClient(property);
            var corsPlugin = CORSPluginConfiguration.builder()
                    .allowOrigin("127.0.0.1")
                    .allowMethods("GET,POST,PUT,DELETE")
                    .allowHeaders("Content-Type,Authorization")
                    .exposeHeaders("X-Total-Count")
                    .maxAge(600)
                    .build();
            var basicAuthPlugin =
                    BasicAuthPluginConfiguration.builder().hideCredentials(true).build();
            var route = RouteRequest.builder()
                    .uri("/*")
                    .hosts(Set.of("test.s3.gabiacloud.com", "test.private.s3.gabiacloud.com"))
                    .plugin(corsPlugin.getName(), corsPlugin)
                    .plugin(basicAuthPlugin.getName(), basicAuthPlugin)
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();
            id = apiClient.create(route);

            var result = apiClient.getById(id);
            assertNotNull(result);
            assertEquals(id, result.getId());
            assertEquals(route.getUri(), result.getUri());
            assertEquals(route.getHosts(), result.getHosts());
            assertNotNull(result.getPlugins());
            assertNotNull(result.getPlugins().get(corsPlugin.getName()));

            var corsPluginConfig = result.getPlugins().get(corsPlugin.getName());
            assertEquals(
                    corsPlugin.getAllowOrigin(),
                    corsPluginConfig.get("allow_origin").asText());
            assertEquals(
                    corsPlugin.getAllowMethods(),
                    corsPluginConfig.get("allow_methods").asText());
            assertEquals(
                    corsPlugin.getAllowHeaders(),
                    corsPluginConfig.get("allow_headers").asText());
            assertEquals(
                    corsPlugin.getExposeHeaders(),
                    corsPluginConfig.get("expose_headers").asText());
            assertEquals(corsPlugin.getMaxAge(), corsPluginConfig.get("max_age").asInt());

            var basicAuthPluginConfig = result.getPlugins().get(basicAuthPlugin.getName());
            assertNotNull(basicAuthPluginConfig);
            assertEquals(
                    basicAuthPlugin.getHideCredentials(),
                    basicAuthPluginConfig.get("hide_credentials").asBoolean());
            assertNotNull(result.getUpstream());
            assert route.getUpstream() != null;
            assertEquals(route.getUpstream().getNodes(), result.getUpstream().getNodes());
        }
    }

    @Nested
    @DisplayName("[Success] Get All Routes")
    class GetAllRoutes {
        private static RouteApiClient apiClient;
        private static String id1;
        private static String id2;

        @AfterAll
        static void tearDown() {
            if (id1 != null) apiClient.delete(id1);
            if (id2 != null) apiClient.delete(id2);
        }

        @Test
        void test(ApiSixProperty property) {
            apiClient = new RouteApiClient(property);
            var route1 = RouteRequest.builder()
                    .uri("/*")
                    .hosts(Set.of("test.s3.gabiacloud.com", "test.private.s3.gabiacloud.com"))
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();
            id1 = apiClient.create(route1);
            var route2 = RouteRequest.builder()
                    .uris(Set.of("/test2", "/test3"))
                    .host("test2.s3.gabiacloud.com")
                    .upstream(UpstreamRequest.builder()
                            .type("roundrobin")
                            .node("172.19.0.12:80", 1)
                            .node("172.19.0.13:80", 2)
                            .build())
                    .build();
            id2 = apiClient.create(route2);
            var result = apiClient.getAll();
            assertNotNull(result);
            assertEquals(2, result.size());
        }
    }

    @Nested
    @DisplayName("[Success] Delete Route by ID")
    class DeleteRouteById {
        private static RouteApiClient apiClient;
        private static String id;

        @Test
        void test(ApiSixProperty property) {
            apiClient = new RouteApiClient(property);
            var route = RouteRequest.builder()
                    .uri("/*")
                    .hosts(Set.of("test.s3.gabiacloud.com", "test.private.s3.gabiacloud.com"))
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();
            id = apiClient.create(route);
            apiClient.delete(id);
            assertThrowsExactly(ApiSixException.class, () -> apiClient.getById(id));
        }
    }
}
