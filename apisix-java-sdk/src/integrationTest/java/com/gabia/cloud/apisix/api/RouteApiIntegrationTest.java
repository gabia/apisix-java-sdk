package com.gabia.cloud.apisix.api;

import static org.junit.jupiter.api.Assertions.*;

import com.gabia.cloud.apisix.annotation.ApiSixTest;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Route;
import com.gabia.cloud.apisix.model.RouteRequest;
import com.gabia.cloud.apisix.model.UpstreamRequest;
import com.gabia.cloud.apisix.plugin.BasicAuthPluginConfiguration;
import com.gabia.cloud.apisix.plugin.CorsPluginConfiguration;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.StreamSupport;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
class RouteApiIntegrationTest {

    @Nested
    @DisplayName("[Success] Create Route")
    class CreateRoute {

        private RouteApi api;

        @BeforeEach
        void beforeEach(RouteApi api) {
            this.api = api;
        }

        @Test
        void test() {

            var corsPlugin = CorsPluginConfiguration.builder()
                    .allowOrigins("*")
                    .allowMethods("GET,POST,PUT,DELETE")
                    .allowHeaders("Content-Type,Authorization")
                    .exposeHeaders("X-Total-Count")
                    .maxAge(600)
                    .build();
            var request = RouteRequest.builder()
                    .uri("/*")
                    .hosts(Set.of("test.s3.gabiacloud.com", "test.private.s3.gabiacloud.com"))
                    .plugin(corsPlugin)
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();

            var entity = api.create(request);
            assertNotNull(entity);
        }
    }

    @Nested
    @DisplayName("[Success] Create Route by ID")
    class ApplyRouteById {
        private static final String id = "test-route";

        private RouteApi api;

        @BeforeEach
        void beforeEach(RouteApi api) {
            this.api = api;
        }

        @Test
        void test() {
            var route = RouteRequest.builder()
                    .uri("/*")
                    .hosts(Set.of("test.s3.gabiacloud.com", "test.private.s3.gabiacloud.com"))
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();

            api.apply(id, route);
        }
    }

    @Nested
    @DisplayName("[Success] Find Route by ID")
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
                    .hosts(Set.of("test.s3.gabiacloud.com", "test.private.s3.gabiacloud.com"))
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
        void test() {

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
    @DisplayName("[Success] Get All Routes")
    class GetAllRoutes {

        private RouteApi api;

        private List<Route> routes = new LinkedList<>();

        @BeforeEach
        void beforeEach(RouteApi api) {
            this.api = api;

            var route1 = RouteRequest.builder()
                    .uri("/*")
                    .hosts(Set.of("test.s3.gabiacloud.com", "test.private.s3.gabiacloud.com"))
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();
            routes.add(api.create(route1));
            var route2 = RouteRequest.builder()
                    .uris(Set.of("/test2", "/test3"))
                    .host("test2.s3.gabiacloud.com")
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
        void test() {

            var result =
                    StreamSupport.stream(api.findAll().spliterator(), false).toList();

            assertNotNull(result);
            assertTrue(result.size() >= 2);
        }
    }

    @Nested
    @DisplayName("[Success] Delete Route by ID")
    class DeleteRouteById {

        private Route route;

        private RouteApi api;

        @BeforeEach
        void beforeEach(RouteApi api) {
            this.api = api;

            var route = RouteRequest.builder()
                    .uri("/*")
                    .hosts(Set.of("test.s3.gabiacloud.com", "test.private.s3.gabiacloud.com"))
                    .upstream(
                            UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                    .build();
            this.route = api.create(route);
        }

        @Test
        void test() {
            api.delete(route);

            assertThrowsExactly(NoSuchElementException.class, () -> api.findById(route));
        }
    }
}
