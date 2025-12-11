package com.gabia.cloud.apisix.model;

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

    @NonNull private final Map<String, String> labels = Collections.emptyMap();

    @Nullable private final UpstreamDiscoveryArguments discoveryArgs;

    @NonNull private final Map<String, Integer> nodes = Collections.emptyMap();

    @Nullable private final UpstreamTls tls;

    @NonNull private final ZonedDateTime createTime;

    @NonNull private final ZonedDateTime updateTime;
}
