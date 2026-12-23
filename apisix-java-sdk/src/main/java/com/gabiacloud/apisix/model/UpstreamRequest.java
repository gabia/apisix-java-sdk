/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.model;

import java.util.Map;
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
public final class UpstreamRequest {

    @Nullable private final String description;

    @Nullable private final String key;

    @Nullable private final Integer retries;

    @Nullable private final Integer retryTimeout;

    @Nullable private final String passHost;

    @Nullable private final String upstreamHost;

    @Nullable private final String type;

    @Nullable private final String hashOn;

    @Nullable private final String name;

    @Nullable private final String scheme;

    @Nullable private final String serviceName;

    @Nullable private final KeepalivePool keepalivePool;

    @Nullable private final Timeout timeout;

    @Nullable private final String discoveryType;

    @Singular
    @Nullable private final Map<String, String> labels;

    @Nullable private final UpstreamDiscoveryArguments discoveryArgs;

    @Nullable @Singular
    private final Map<String, Integer> nodes;

    @Nullable private final UpstreamTls tls;

    public static UpstreamRequest.@NonNull UpstreamRequestBuilder from(@NonNull Upstream upstream) {
        return UpstreamRequest.builder()
                .name(upstream.getName())
                .description(upstream.getDescription())
                .key(upstream.getKey())
                .retries(upstream.getRetries())
                .retryTimeout(upstream.getRetryTimeout())
                .passHost(upstream.getPassHost())
                .upstreamHost(upstream.getUpstreamHost())
                .type(upstream.getType())
                .hashOn(upstream.getHashOn())
                .scheme(upstream.getScheme())
                .serviceName(upstream.getServiceName())
                .keepalivePool(upstream.getKeepalivePool())
                .timeout(upstream.getTimeout())
                .discoveryType(upstream.getDiscoveryType())
                .labels(upstream.getLabels())
                .discoveryArgs(upstream.getDiscoveryArgs())
                .nodes(upstream.getNodes())
                .tls(upstream.getTls());
    }
}
