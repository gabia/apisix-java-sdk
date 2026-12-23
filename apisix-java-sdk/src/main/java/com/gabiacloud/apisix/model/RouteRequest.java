/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.model;

import com.gabiacloud.apisix.plugin.PluginConfiguration;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Singular;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@Getter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class RouteRequest {

    @Nullable private final String id;

    @Nullable private final String name;

    @Nullable private final String desc;

    @Singular
    @Nullable private final Map<String, String> labels;

    @Nullable private final Integer status;

    @Nullable private final Boolean enableWebsocket;

    @Nullable private final Integer priority;

    @Nullable private final Map<String, PluginConfiguration> plugins;

    @Nullable private final String filterFunc;

    @Nullable private final List<Object> vars;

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

    @Singular
    @Nullable private final Set<String> methods;

    @Nullable private final Timeout timeout;

    @NonNull public static RouteRequestBuilder from(@NonNull Route route) {
        return RouteRequest.builder()
                .id(route.getId())
                .name(route.getName())
                .desc(route.getDesc())
                .labels(route.getLabels())
                .status(route.getStatus())
                .enableWebsocket(route.getEnableWebsocket())
                .priority(route.getPriority())
                .plugins(route.getPlugins())
                .filterFunc(route.getFilterFunc())
                .vars(route.getVars())
                .scriptId(route.getScriptId())
                .script(route.getScript())
                .serviceId(route.getServiceId())
                .pluginConfigId(route.getPluginConfigId())
                .upstreamId(route.getUpstreamId())
                .upstream(
                        route.getUpstream() != null
                                ? UpstreamRequest.from(route.getUpstream()).build()
                                : null)
                .hosts(route.getHosts())
                .host(route.getHost())
                .uri(route.getUri())
                .uris(route.getUris())
                .remoteAddrs(route.getRemoteAddrs())
                .remoteAddr(route.getRemoteAddr())
                .methods(route.getMethods())
                .timeout(route.getTimeout());
    }

    public static final class RouteRequestBuilder {

        private final Map<String, PluginConfiguration> plugins = new HashMap<>();

        @NonNull public RouteRequestBuilder plugin(@NonNull PluginConfiguration configuration) {
            plugins.put(configuration.getName(), configuration);
            return this;
        }

        @NonNull public RouteRequestBuilder plugins(@NonNull Collection<? extends PluginConfiguration> plugins) {
            for (var plugin : plugins) {
                this.plugins.put(plugin.getName(), plugin);
            }
            return this;
        }

        @NonNull public RouteRequestBuilder clearPlugins() {
            plugins.clear();
            return this;
        }
    }
}
