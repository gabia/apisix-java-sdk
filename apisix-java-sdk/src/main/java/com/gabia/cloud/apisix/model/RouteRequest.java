package com.gabia.cloud.apisix.model;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import java.util.Map;
import java.util.Set;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Singular;
import org.jspecify.annotations.Nullable;

@Getter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class RouteRequest {

    @Nullable private final String id;

    @Nullable private final String name;

    @Nullable private final String desc;

    @Nullable private final Map<String, String> labels;

    private final int status;

    private final boolean enableWebsocket;

    private final int priority;

    @Nullable @Singular
    private final Map<String, PluginConfiguration> plugins;

    @Nullable private final String filterFunction;

    @Nullable private final String scriptId;

    @Nullable private final String script;

    @Nullable private final String serviceId;

    @Nullable private final String pluginConfigId;

    @Nullable private final String upstreamId;

    @Nullable private final UpstreamRequest upstream;

    @Nullable private final Set<String> hosts;

    @Nullable private final String host;

    @Nullable private final String uri;

    @Nullable private final Set<String> uris;

    @Nullable private final Set<String> remoteAddrs;

    @Nullable private final String remoteAddr;

    @Nullable private final Set<String> methods;

    @Nullable private final Timeout timeout;
}
