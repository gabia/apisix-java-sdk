package com.gabia.cloud.apisix.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Singular;
import lombok.ToString;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@Getter
@Builder
@ToString
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class ServiceRequest {

    @Nullable private Map<String, PluginConfiguration> plugins;

    @Nullable private UpstreamRequest upstream;

    @Nullable private String upstreamId;

    @Nullable private String name;

    @Nullable private String desc;

    @Singular
    @Nullable private Map<String, String> labels;

    @Nullable private Boolean enableWebsocket;

    @Singular
    @Nullable private List<String> hosts;

    @NonNull public static ServiceRequestBuilder from(@NonNull Service service) {
        return ServiceRequest.builder()
                .plugins(service.getPlugins())
                .upstreamId(service.getUpstreamId())
                .upstream(
                        service.getUpstream() != null
                                ? UpstreamRequest.from(service.getUpstream()).build()
                                : null)
                .name(service.getName())
                .desc(service.getDesc())
                .labels(service.getLabels())
                .enableWebsocket(service.getEnableWebsocket())
                .hosts(service.getHosts());
    }

    public static final class ServiceRequestBuilder {

        private final Map<String, PluginConfiguration> plugins = new HashMap<>();

        @NonNull public ServiceRequestBuilder plugin(@NonNull PluginConfiguration configuration) {
            plugins.put(configuration.getName(), configuration);
            return this;
        }

        @NonNull public ServiceRequestBuilder plugins(@NonNull Collection<? extends PluginConfiguration> configurations) {
            for (PluginConfiguration configuration : configurations) {
                plugins.put(configuration.getName(), configuration);
            }
            return this;
        }

        @NonNull public ServiceRequestBuilder clearPlugins() {
            plugins.clear();
            return this;
        }
    }
}
