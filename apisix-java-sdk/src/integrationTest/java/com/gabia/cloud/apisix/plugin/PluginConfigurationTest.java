package com.gabia.cloud.apisix.plugin;

import static org.junit.jupiter.api.Assertions.fail;

import com.gabia.cloud.apisix.annotation.ApiSixTest;
import com.gabia.cloud.apisix.api.RouteApiClient;
import com.gabia.cloud.apisix.model.RouteRequest;
import com.gabia.cloud.apisix.model.UpstreamRequest;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@ApiSixTest
public class PluginConfigurationTest {

    @Test
    @DisplayName("proxy-rewrite")
    void proxyRewriteConfigTest(ApiSixProperty property) {
        var apiClient = new RouteApiClient(property);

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
                .plugin(config.getName(), config)
                .upstream(UpstreamRequest.builder().node("172.19.0.11:80", 1).build())
                .build();

        try {
            apiClient.create(route);
        } catch (Exception e) {
            fail();
        }
    }
}
