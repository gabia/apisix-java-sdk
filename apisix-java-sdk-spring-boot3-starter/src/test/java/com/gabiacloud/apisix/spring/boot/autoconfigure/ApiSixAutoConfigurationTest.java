/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.spring.boot.autoconfigure;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabiacloud.apisix.api.ConsumerApi;
import com.gabiacloud.apisix.api.ConsumerGroupApi;
import com.gabiacloud.apisix.api.CredentialApi;
import com.gabiacloud.apisix.api.GlobalRuleApi;
import com.gabiacloud.apisix.api.PluginConfigApi;
import com.gabiacloud.apisix.api.PluginMetadataApi;
import com.gabiacloud.apisix.api.RouteApi;
import com.gabiacloud.apisix.api.ServiceApi;
import com.gabiacloud.apisix.api.UpstreamApi;
import com.gabiacloud.apisix.component.ApiSixRequestExecutor;
import com.gabiacloud.apisix.component.ApisixRequestProcessor;
import com.gabiacloud.apisix.model.Route;
import com.gabiacloud.apisix.plugin.CorsPluginConfiguration;
import com.gabiacloud.apisix.property.ApiSixProperty;
import lombok.NoArgsConstructor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

@SpringBootTest(properties = {"apisix.host=http://localhost:9180", "apisix.api-key=test-api-key"})
class ApiSixAutoConfigurationTest {

    @Autowired
    private ApiSixProperty apiSixProperty;

    @Autowired
    @Qualifier("apiSixObjectMapper") private ObjectMapper apiSixObjectMapper;

    @Autowired
    private ApisixRequestProcessor apisixRequestProcessor;

    @Autowired
    private ApiSixRequestExecutor apiSixRequestExecutor;

    @Autowired
    private ConsumerGroupApi consumerGroupApi;

    @Autowired
    private ConsumerApi consumerApi;

    @Autowired
    private CredentialApi credentialApi;

    @Autowired
    private RouteApi routeApi;

    @Autowired
    private ServiceApi serviceApi;

    @Autowired
    private UpstreamApi upstreamApi;

    @Autowired
    private PluginConfigApi pluginConfigApi;

    @Autowired
    private GlobalRuleApi globalRuleApi;

    @Autowired
    private PluginMetadataApi pluginMetadataApi;

    @Test
    @DisplayName("[성공] APISIX starter 기본 빈 생성")
    void test() {
        assertNotNull(apiSixProperty);
        assertNotNull(apiSixObjectMapper);
        assertNotNull(apisixRequestProcessor);
        assertNotNull(apiSixRequestExecutor);
        assertNotNull(consumerGroupApi);
        assertNotNull(consumerApi);
        assertNotNull(credentialApi);
        assertNotNull(routeApi);
        assertNotNull(serviceApi);
        assertNotNull(upstreamApi);
        assertNotNull(pluginConfigApi);
        assertNotNull(globalRuleApi);
        assertNotNull(pluginMetadataApi);
    }

    @Test
    @DisplayName("[성공] PluginConfiguration 역직렬화 동작 유지")
    void shouldDeserializePluginConfiguration() throws Exception {
        var route = apiSixObjectMapper.readValue("""
                {
                  "plugins": {
                    "cors": {
                      "allow_origins": "*",
                      "allow_methods": "GET"
                    }
                  }
                }
                """, Route.class);

        var cors = route.getPlugin("cors", CorsPluginConfiguration.class);
        assertThat(cors).isNotNull();
        assertThat(cors.getAllowOrigins()).isEqualTo("*");
        assertThat(cors.getAllowMethods()).isEqualTo("GET");
    }

    @Nested
    @DisplayName("@Validated 유효성 검증")
    class ValidationTest {

        private final ApplicationContextRunner contextRunner =
                new ApplicationContextRunner().withConfiguration(AutoConfigurations.of(ApiSixAutoConfiguration.class));

        @Test
        @DisplayName("[성공] 유효한 host와 api-key 설정 시 컨텍스트 정상 로드")
        void shouldLoadContextWithValidProperties() {
            contextRunner
                    .withPropertyValues("apisix.host=http://localhost:9180", "apisix.api-key=valid-key")
                    .run(context -> assertThat(context).hasNotFailed());
        }

        @Test
        @DisplayName("[실패] apisix.host 미설정 시 @NotNull 위반으로 컨텍스트 로드 실패")
        void shouldFailWhenHostIsAbsent() {
            contextRunner
                    .withPropertyValues("apisix.api-key=valid-key")
                    .run(context -> assertThat(context).hasFailed());
        }

        @Test
        @DisplayName("[실패] apisix.api-key 미설정 시 @NotBlank 위반으로 컨텍스트 로드 실패")
        void shouldFailWhenApiKeyIsAbsent() {
            contextRunner
                    .withPropertyValues("apisix.host=http://localhost:9180")
                    .run(context -> assertThat(context).hasFailed());
        }

        @Test
        @DisplayName("[실패] apisix.api-key가 빈 문자열이면 @NotBlank 위반으로 컨텍스트 로드 실패")
        void shouldFailWhenApiKeyIsEmpty() {
            contextRunner
                    .withPropertyValues("apisix.host=http://localhost:9180", "apisix.api-key=")
                    .run(context -> assertThat(context).hasFailed());
        }

        @Test
        @DisplayName("[실패] apisix.api-key가 공백 문자열이면 @NotBlank 위반으로 컨텍스트 로드 실패")
        void shouldFailWhenApiKeyIsBlank() {
            contextRunner
                    .withPropertyValues("apisix.host=http://localhost:9180", "apisix.api-key=   ")
                    .run(context -> assertThat(context).hasFailed());
        }
    }

    @NoArgsConstructor
    @SpringBootApplication
    private static class TestApplication {

        public static void main(String[] args) {
            SpringApplication.run(TestApplication.class, args);
        }
    }
}
