/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import com.gabiacloud.apisix.annotation.ApiSixTest;
import com.gabiacloud.apisix.exception.ApiSixException;
import com.gabiacloud.apisix.model.Consumer;
import com.gabiacloud.apisix.model.ConsumerGroupRequest;
import com.gabiacloud.apisix.model.ConsumerRequest;
import com.gabiacloud.apisix.model.CredentialRequest;
import com.gabiacloud.apisix.model.GlobalRuleRequest;
import com.gabiacloud.apisix.model.PluginConfigRequest;
import com.gabiacloud.apisix.model.RouteRequest;
import com.gabiacloud.apisix.model.ServiceRequest;
import com.gabiacloud.apisix.model.UpstreamRequest;
import com.gabiacloud.apisix.model.UserNamed;
import com.gabiacloud.apisix.plugin.BasicAuthPluginConfiguration;
import com.gabiacloud.apisix.plugin.FileLoggerPluginMetadataConfiguration;
import com.gabiacloud.apisix.property.ApiSixProperty;
import java.net.URI;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.stream.Stream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

@ApiSixTest
final class IdentifierPathEscapeIntegrationTest {

    private static final List<String> ESCAPING_NAMES = List.of(
            "../consumers/victim_user",
            "a/b",
            "x?force=true",
            "x#y",
            ".",
            "..",
            "%2e%2e",
            "a%2Fb",
            "//evil.example",
            "https://evil.example",
            "scheme:x",
            "has space");

    private static final List<String> ESCAPING_IDS =
            Stream.concat(ESCAPING_NAMES.stream(), Stream.of("a".repeat(65))).toList();

    private static final Map<String, BiConsumer<Apis, String>> USERNAME_OPERATIONS = new LinkedHashMap<>();

    private static final Map<String, BiConsumer<Apis, String>> ID_OPERATIONS = new LinkedHashMap<>();

    static {
        USERNAME_OPERATIONS.put(
                "ConsumerApi.findById", (apis, username) -> apis.consumer().findById(username));
        USERNAME_OPERATIONS.put(
                "ConsumerApi.delete", (apis, username) -> apis.consumer().delete(() -> username));
        USERNAME_OPERATIONS.put(
                "CredentialApi.findAll",
                (apis, username) -> apis.credential().findAll(() -> username).iterator());
        ID_OPERATIONS.put(
                "ConsumerGroupApi.findById", (apis, id) -> apis.consumerGroup().findById(id));
        ID_OPERATIONS.put(
                "ConsumerGroupApi.apply",
                (apis, id) -> apis.consumerGroup()
                        .apply(id, ConsumerGroupRequest.builder().build()));
        ID_OPERATIONS.put(
                "CredentialApi.findById", (apis, id) -> apis.credential().findById(() -> "victim_user", id));
        ID_OPERATIONS.put(
                "CredentialApi.delete", (apis, id) -> apis.credential().delete(() -> "victim_user", id));
        ID_OPERATIONS.put(
                "GlobalRuleApi.findById", (apis, id) -> apis.globalRule().findById(id));
        ID_OPERATIONS.put(
                "GlobalRuleApi.apply",
                (apis, id) ->
                        apis.globalRule().apply(id, GlobalRuleRequest.builder().build()));
        ID_OPERATIONS.put(
                "GlobalRuleApi.delete", (apis, id) -> apis.globalRule().delete(() -> id));
        ID_OPERATIONS.put(
                "PluginConfigApi.findById", (apis, id) -> apis.pluginConfig().findById(id));
        ID_OPERATIONS.put(
                "PluginConfigApi.apply",
                (apis, id) -> apis.pluginConfig()
                        .apply(id, PluginConfigRequest.builder().build()));
        ID_OPERATIONS.put(
                "PluginConfigApi.delete", (apis, id) -> apis.pluginConfig().delete(() -> id));
        ID_OPERATIONS.put(
                "PluginMetadataApi.findById",
                (apis, id) -> apis.pluginMetadata().findById(id, FileLoggerPluginMetadataConfiguration.class));
        ID_OPERATIONS.put(
                "PluginMetadataApi.apply", (apis, id) -> apis.pluginMetadata().apply(() -> id));
        ID_OPERATIONS.put(
                "PluginMetadataApi.delete", (apis, id) -> apis.pluginMetadata().delete(id));
        ID_OPERATIONS.put("RouteApi.findById", (apis, id) -> apis.route().findById(id));
        ID_OPERATIONS.put(
                "RouteApi.apply",
                (apis, id) -> apis.route().apply(id, RouteRequest.builder().build()));
        ID_OPERATIONS.put("RouteApi.delete", (apis, id) -> apis.route().delete(() -> id));
        ID_OPERATIONS.put("ServiceApi.findById", (apis, id) -> apis.service().findById(id));
        ID_OPERATIONS.put(
                "ServiceApi.apply",
                (apis, id) -> apis.service().apply(id, ServiceRequest.builder().build()));
        ID_OPERATIONS.put("ServiceApi.delete", (apis, id) -> apis.service().delete(() -> id));
        ID_OPERATIONS.put("UpstreamApi.findById", (apis, id) -> apis.upstream().findById(id));
        ID_OPERATIONS.put(
                "UpstreamApi.apply",
                (apis, id) ->
                        apis.upstream().apply(id, UpstreamRequest.builder().build()));
        ID_OPERATIONS.put("UpstreamApi.delete", (apis, id) -> apis.upstream().delete(() -> id));
    }

    private static CredentialRequest credentialRequest() {
        return CredentialRequest.builder()
                .name("stolen")
                .plugin(BasicAuthPluginConfiguration.builder()
                        .username("attacker")
                        .password("attacker")
                        .build())
                .build();
    }

    private record Apis(
            ConsumerApi consumer,
            ConsumerGroupApi consumerGroup,
            CredentialApi credential,
            GlobalRuleApi globalRule,
            PluginConfigApi pluginConfig,
            PluginMetadataApi pluginMetadata,
            RouteApi route,
            ServiceApi service,
            UpstreamApi upstream) {}

    static Stream<Arguments> escapingIdOperations() {
        return Stream.concat(cross(USERNAME_OPERATIONS, ESCAPING_NAMES), cross(ID_OPERATIONS, ESCAPING_IDS));
    }

    private static Stream<Arguments> cross(Map<String, BiConsumer<Apis, String>> operations, List<String> values) {
        return operations.entrySet().stream()
                .flatMap(operation ->
                        values.stream().map(value -> Arguments.of(operation.getKey(), value, operation.getValue())));
    }

    @Nested
    @DisplayName("[실패] 단일 경로 구간이 아닌 식별자로 Admin API 호출")
    final class EscapingIdentifier {

        private Apis apis;

        @BeforeEach
        void beforeEach(
                ConsumerApi consumer,
                ConsumerGroupApi consumerGroup,
                CredentialApi credential,
                GlobalRuleApi globalRule,
                PluginConfigApi pluginConfig,
                PluginMetadataApi pluginMetadata,
                RouteApi route,
                ServiceApi service,
                UpstreamApi upstream) {
            apis = new Apis(
                    consumer,
                    consumerGroup,
                    credential,
                    globalRule,
                    pluginConfig,
                    pluginMetadata,
                    route,
                    service,
                    upstream);
        }

        @ParameterizedTest(name = "{0}(\"{1}\")")
        @MethodSource("com.gabiacloud.apisix.api.IdentifierPathEscapeIntegrationTest#escapingIdOperations")
        @DisplayName("[실패] 요청 전송 전 식별자 거부")
        void rejectsBeforeSending(String operation, String id, BiConsumer<Apis, String> call) {
            var exception = assertThrows(ApiSixException.class, () -> call.accept(apis, id));

            assertTrue(
                    exception.getMessage().startsWith("Invalid "),
                    () -> "요청 전 검증이 아닌 다른 이유로 실패했다: " + exception.getMessage());
        }
    }

    @Nested
    @DisplayName("[실패] 다른 Consumer 의 credential 경로로 이탈")
    final class CredentialEscape {

        private ConsumerApi consumerApi;

        private CredentialApi api;

        private Consumer attacker;

        private Consumer victim;

        @BeforeEach
        void beforeEach(ConsumerApi consumerApi, CredentialApi api) {
            this.consumerApi = consumerApi;
            this.api = api;
            attacker = consumerApi.apply(
                    ConsumerRequest.builder().username("attacker_user").build());
            victim = consumerApi.apply(
                    ConsumerRequest.builder().username("victim_user").build());
        }

        @AfterEach
        void afterEach() {
            consumerApi.delete(attacker);
            consumerApi.delete(victim);
        }

        @Test
        @DisplayName("[실패] credential id 의 ../ 로 다른 Consumer 의 credential 생성 차단")
        void rejectsDotSegmentInCredentialId() {
            assertThrows(
                    ApiSixException.class,
                    () -> api.apply(attacker, "../../victim_user/credentials/stolen", credentialRequest()));

            assertNull(api.findById(victim, "stolen"));
        }

        @Test
        @DisplayName("[실패] username 의 ../ 로 다른 Consumer 의 credential 생성 차단")
        void rejectsDotSegmentInUsername() {
            UserNamed escaping = () -> "attacker_user/../victim_user";

            assertThrows(ApiSixException.class, () -> api.apply(escaping, "stolen", credentialRequest()));

            assertNull(api.findById(victim, "stolen"));
        }

        @Test
        @DisplayName("[실패] username 의 호스트 변경으로 Admin 키 전송 차단")
        void rejectsAuthorityInUsername(ApiSixProperty property) {
            var host = property.getHost();
            assumeTrue("localhost".equals(host.getHost()), "다른 authority 로 같은 APISIX 에 닿으려면 localhost 여야 한다");
            UserNamed escaping = () -> "//127.0.0.1:" + host.getPort() + "/apisix/admin/consumers/victim_user";

            assertThrows(ApiSixException.class, () -> api.findAll(escaping).iterator());
        }
    }

    @Nested
    @DisplayName("[실패] 설정 호스트의 Admin API 밖으로 요청 생성")
    final class RequestOutsideAdminApi {

        private ApiSixProperty property;

        @BeforeEach
        void beforeEach(ApiSixProperty property) {
            this.property = property;
        }

        @ParameterizedTest
        @ValueSource(
                strings = {
                    "//evil.example/apisix/admin/routes",
                    "http://evil.example/apisix/admin/routes",
                    "/x",
                    "/apisix/adminx/routes",
                    "/apisix/admin/routes/../../x",
                    "/apisix/admin/routes/./r1",
                    "/apisix/admin/routes/%2e%2e",
                    "/apisix/admin/routes/a%2Fb",
                    "/apisix/admin/routes/r1#frag",
                })
        @DisplayName("[실패] 다른 호스트 또는 /apisix/admin/ 밖 URI 로 요청 생성 거부")
        void rejectsUriOutsideAdminApi(String uri) {
            assertThrows(ApiSixException.class, () -> property.newRequest(URI.create(uri)));
        }

        @Test
        @DisplayName("[실패] 설정 호스트와 scheme 이 다른 URI 로 요청 생성 거부")
        void rejectsDifferentScheme() {
            var host = property.getHost();
            var other = URI.create(("http".equals(host.getScheme()) ? "https" : "http") + "://" + host.getRawAuthority()
                    + "/apisix/admin/routes");

            assertThrows(ApiSixException.class, () -> property.newRequest(other));
        }

        @Test
        @DisplayName("[성공] 설정 호스트의 Admin API 경로로 요청 생성")
        void buildsRequestInsideAdminApi() {
            var request = property.newRequest(URI.create("/apisix/admin/routes/r1?force=true"))
                    .GET()
                    .build();

            assertEquals(property.getHost().resolve("/apisix/admin/routes/r1?force=true"), request.uri());
            assertEquals(
                    property.getApiKey(),
                    request.headers().firstValue("X-API-KEY").orElseThrow());
        }
    }
}
