package com.gabia.cloud.apisix.model;

import com.fasterxml.jackson.databind.JsonNode;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@Getter
@ToString
@NoArgsConstructor(force = true, access = AccessLevel.PRIVATE)
@EqualsAndHashCode(onlyExplicitlyIncluded = true, cacheStrategy = EqualsAndHashCode.CacheStrategy.LAZY)
public final class RouteResponse {

    @NonNull @EqualsAndHashCode.Include
    private final String id;

    @Nullable private final String name;

    @Nullable private final String desc;

    @Nullable private final Map<String, String> labels;

    private final int status;

    private final boolean enableWebsocket;

    private final int priority;

    @Nullable private final Map<String, JsonNode> plugins;

    @Nullable private final String filterFunction;

    @Nullable private final String scriptId;

    @Nullable private final String script;

    @Nullable private final String serviceId;

    @Nullable private final String pluginConfigId;

    @Nullable private final String upstreamId;

    @Nullable private final UpstreamResponse upstream;

    @Nullable private final Set<String> hosts;

    @Nullable private final String host;

    @Nullable private final String uri;

    @Nullable private final Set<String> uris;

    @Nullable private final Set<String> remoteAddrs;

    @Nullable private final String remoteAddr;

    @Nullable private final Set<String> methods;

    @Nullable private final Timeout timeout;

    @NonNull private final Instant createTime;

    @NonNull private final Instant updateTime;
}
