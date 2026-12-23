/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.model;

import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.Map;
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
@EqualsAndHashCode(cacheStrategy = EqualsAndHashCode.CacheStrategy.LAZY, onlyExplicitlyIncluded = true)
public final class Upstream implements Identifiable, Labelable, Auditable {

    @EqualsAndHashCode.Include
    @Nullable private final String id;

    @Nullable private String description;

    @Nullable private String key;

    @Nullable private Integer retries;

    @Nullable private Integer retryTimeout;

    @Nullable private String passHost;

    @Nullable private String upstreamHost;

    @Nullable private String type;

    @Nullable private String hashOn;

    @Nullable private String name;

    @Nullable private String scheme;

    @Nullable private String serviceName;

    @Nullable private KeepalivePool keepalivePool;

    @Nullable private Timeout timeout;

    @Nullable private String discoveryType;

    @NonNull private Map<String, String> labels = Collections.emptyMap();

    @Nullable private UpstreamDiscoveryArguments discoveryArgs;

    @NonNull private Map<String, Integer> nodes = Collections.emptyMap();

    @Nullable private UpstreamTls tls;

    @NonNull private ZonedDateTime createTime;

    @NonNull private ZonedDateTime updateTime;
}
